package ru.blackrandcrf.wbchat

import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.request.forms.FormBuilder
import io.ktor.client.request.forms.formData
import io.ktor.client.request.forms.submitFormWithBinaryData
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsBytes
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.Headers
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType
import io.ktor.http.isSuccess
import kotlinx.coroutines.delay
import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.SerializationException
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.serializer
import ru.blackrandcrf.wbchat.models.ApiResponse
import ru.blackrandcrf.wbchat.models.Failure
import ru.blackrandcrf.wbchat.models.InputFile
import java.io.Closeable
import java.io.IOException

/**
 * Клиент WB Chat Bot API.
 *
 * Базовый адрес: `https://chat.wb.ru/v3/api/bot<токен>/<метод>`.
 */
class WbChatClient(
    val config: WbChatConfig,
    httpClient: HttpClient? = null,
) : Closeable {

    constructor(token: String) : this(WbChatConfig(token = token))

    private val ownsHttpClient: Boolean = httpClient == null

    internal val httpClient: HttpClient = httpClient ?: HttpClient(CIO) {
        install(HttpTimeout) {
            connectTimeoutMillis = config.connectTimeoutMs
            requestTimeoutMillis = config.requestTimeoutMs
            socketTimeoutMillis = config.requestTimeoutMs
        }
    }

    val json: Json = Json {
        ignoreUnknownKeys = true
        encodeDefaults = false
        explicitNulls = false
    }

    private val normalizedBaseUrl: String = config.baseUrl.trimEnd('/')

    internal fun methodUrl(method: String): String =
        "$normalizedBaseUrl/bot${config.token}/$method"

    internal fun fileUrl(filePath: String): String {
        val cleanPath = filePath.trimStart('/')
        return "$normalizedBaseUrl/file/bot${config.token}/$cleanPath"
    }

    internal suspend inline fun <reified Res : Any> postEmpty(method: String): Res =
        executeWithRetry {
            val response = try {
                httpClient.post(methodUrl(method))
            } catch (e: IOException) {
                throw WbChatNetworkException("Network error calling $method", e)
            }
            parseResponse(method, response, serializer<ApiResponse<Res>>())
        }

    internal suspend inline fun <reified Req : Any, reified Res : Any> postJson(
        method: String,
        body: Req,
    ): Res = executeWithRetry {
        val payload = json.encodeToString(body)
        val response = try {
            httpClient.post(methodUrl(method)) {
                contentType(ContentType.Application.Json)
                setBody(payload)
            }
        } catch (e: IOException) {
            throw WbChatNetworkException("Network error calling $method", e)
        }
        parseResponse(method, response, serializer<ApiResponse<Res>>())
    }

    internal suspend inline fun <reified Res : Any> postMultipart(
        method: String,
        noinline block: FormBuilder.() -> Unit,
    ): Res = executeWithRetry {
        val response = try {
            httpClient.submitFormWithBinaryData(
                url = methodUrl(method),
                formData = formData(block),
            )
        } catch (e: IOException) {
            throw WbChatNetworkException("Network error calling $method", e)
        }
        parseResponse(method, response, serializer<ApiResponse<Res>>())
    }

    internal suspend fun getFileBytes(filePath: String): ByteArray = executeWithRetry {
        val response = try {
            httpClient.get(fileUrl(filePath))
        } catch (e: IOException) {
            throw WbChatNetworkException("Network error downloading file $filePath", e)
        }
        if (!response.status.isSuccess()) {
            val text = response.bodyAsText()
            val failure = runCatching { json.decodeFromString<Failure>(text) }.getOrNull()
            if (failure != null) {
                throw WbChatApiException(
                    errorCode = failure.errorCode,
                    description = failure.description,
                    retryAfter = failure.parameters?.retryAfter,
                    httpStatus = response.status.value,
                )
            }
            throw WbChatApiException(
                errorCode = response.status.value,
                description = text.ifBlank { response.status.description },
                httpStatus = response.status.value,
            )
        }
        response.bodyAsBytes()
    }

    @PublishedApi
    internal suspend fun <T> executeWithRetry(block: suspend () -> T): T {
        var attempt = 0
        while (true) {
            try {
                return block()
            } catch (e: WbChatApiException) {
                if (e.isRateLimited && attempt < config.maxRetriesOn429) {
                    val delaySeconds = (e.retryAfter ?: 1).coerceAtLeast(1)
                    attempt++
                    delay(delaySeconds * 1000L)
                    continue
                }
                throw e
            }
        }
    }

    @PublishedApi
    internal suspend fun <Res : Any> parseResponse(
        method: String,
        response: HttpResponse,
        deserializer: DeserializationStrategy<ApiResponse<Res>>,
    ): Res {
        val rawBody = response.bodyAsText()
        val parsed = try {
            json.decodeFromString(deserializer, rawBody)
        } catch (e: SerializationException) {
            if (!response.status.isSuccess()) {
                throw WbChatApiException(
                    errorCode = response.status.value,
                    description = rawBody.ifBlank { response.status.description },
                    httpStatus = response.status.value,
                )
            }
            throw WbChatSerializationException("Failed to deserialize response for $method: ${e.message}", e)
        }

        if (!parsed.ok || parsed.result == null) {
            throw WbChatApiException(
                errorCode = parsed.errorCode ?: response.status.value,
                description = parsed.description ?: response.status.description,
                retryAfter = parsed.parameters?.retryAfter,
                httpStatus = response.status.value,
            )
        }
        return parsed.result
    }

    override fun close() {
        if (ownsHttpClient) {
            httpClient.close()
        }
    }
}

internal fun FormBuilder.appendInputFile(fieldName: String, file: InputFile) {
    when (file) {
        is InputFile.FileId -> append(fieldName, file.fileId)
        is InputFile.Url -> append(fieldName, file.url)
        is InputFile.Bytes -> append(
            key = fieldName,
            value = file.bytes,
            headers = Headers.build {
                append(HttpHeaders.ContentDisposition, "form-data; name=\"$fieldName\"; filename=\"${file.fileName}\"")
                append(HttpHeaders.ContentType, file.contentType)
            }
        )
        is InputFile.LocalFile -> append(
            key = fieldName,
            value = file.file.readBytes(),
            headers = Headers.build {
                append(HttpHeaders.ContentDisposition, "form-data; name=\"$fieldName\"; filename=\"${file.file.name}\"")
                append(HttpHeaders.ContentType, file.contentType)
            }
        )
    }
}

internal fun InputFile.isUpload(): Boolean =
    this is InputFile.Bytes || this is InputFile.LocalFile
