package ru.blackrandcrf.wbchat

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.isActive
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import ru.blackrandcrf.wbchat.models.Update
import ru.blackrandcrf.wbchat.models.UpdateType
import ru.blackrandcrf.wbchat.models.WebhookInfo

@Serializable
private data class GetUpdatesRequest(
    val offset: Long? = null,
    val limit: Int? = null,
    val timeout: Int? = null,
    @SerialName("allowed_updates") val allowedUpdates: List<String>? = null,
)

@Serializable
private data class SetWebhookRequest(
    val url: String,
    @SerialName("secret_token") val secretToken: String? = null,
    @SerialName("max_connections") val maxConnections: Int? = null,
    @SerialName("allowed_updates") val allowedUpdates: List<String>? = null,
    @SerialName("drop_pending_updates") val dropPendingUpdates: Boolean? = null,
)

@Serializable
private data class DeleteWebhookRequest(
    @SerialName("drop_pending_updates") val dropPendingUpdates: Boolean? = null,
)

/**
 * Забирает обновления опросом (`getUpdates`).
 */
suspend fun WbChatClient.getUpdates(
    offset: Long? = null,
    limit: Int? = null,
    timeout: Int? = null,
    allowedUpdates: List<String>? = null,
): List<Update> = postJson(
    "getUpdates",
    GetUpdatesRequest(
        offset = offset,
        limit = limit,
        timeout = timeout,
        allowedUpdates = allowedUpdates,
    ),
)

/**
 * Удобная перегрузка `getUpdates` с [UpdateType].
 */
suspend fun WbChatClient.getUpdates(
    offset: Long? = null,
    limit: Int? = null,
    timeout: Int? = null,
    allowedUpdateTypes: Set<UpdateType>,
): List<Update> = getUpdates(
    offset = offset,
    limit = limit,
    timeout = timeout,
    allowedUpdates = allowedUpdateTypes.map { it.value },
)

/**
 * Задаёт адрес, на который сервис присылает обновления (`setWebhook`).
 */
suspend fun WbChatClient.setWebhook(
    url: String,
    secretToken: String? = null,
    maxConnections: Int? = null,
    allowedUpdates: List<String>? = null,
    dropPendingUpdates: Boolean? = null,
): Boolean = postJson(
    "setWebhook",
    SetWebhookRequest(
        url = url,
        secretToken = secretToken,
        maxConnections = maxConnections,
        allowedUpdates = allowedUpdates,
        dropPendingUpdates = dropPendingUpdates,
    ),
)

/**
 * Снимает вебхук (`deleteWebhook`).
 */
suspend fun WbChatClient.deleteWebhook(
    dropPendingUpdates: Boolean? = null,
): Boolean = postJson(
    "deleteWebhook",
    DeleteWebhookRequest(dropPendingUpdates = dropPendingUpdates),
)

/**
 * Состояние вебхука (`getWebhookInfo`).
 */
suspend fun WbChatClient.getWebhookInfo(): WebhookInfo =
    postEmpty("getWebhookInfo")

/**
 * Бот отпускает своё соединение с сервисом (`close`).
 */
suspend fun WbChatClient.closeConnection(): Boolean =
    postEmpty("close")

/**
 * То же, что `close` (`logOut`).
 */
suspend fun WbChatClient.logOut(): Boolean =
    postEmpty("logOut")

/**
 * Бесконечный [Flow] обновлений через long polling (`getUpdates`).
 * Автоматически сдвигает `offset = update_id + 1` после каждого обновления.
 */
fun WbChatClient.updatesFlow(
    initialOffset: Long? = null,
    limit: Int = 100,
    timeoutSeconds: Int = 30,
    allowedUpdates: List<String>? = null,
    errorDelayMs: Long = 3_000L,
    onError: (suspend (Throwable) -> Unit)? = null,
): Flow<Update> = flow {
    var offset = initialOffset
    while (currentCoroutineContext().isActive) {
        try {
            val updates = getUpdates(
                offset = offset,
                limit = limit,
                timeout = timeoutSeconds,
                allowedUpdates = allowedUpdates,
            )
            for (update in updates) {
                offset = update.updateId + 1
                emit(update)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Throwable) {
            onError?.invoke(e)
            if (e is WbChatApiException && e.isRateLimited && e.retryAfter != null) {
                delay(e.retryAfter * 1000L)
            } else {
                delay(errorDelayMs)
            }
        }
    }
}

/**
 * Разбирает JSON входящего вебхук-обновления и при необходимости проверяет заголовок
 * `X-Telegram-Bot-Api-Secret-Token`.
 */
fun WbChatClient.parseWebhookUpdate(
    body: String,
    secretTokenHeader: String? = null,
    expectedSecretToken: String? = null,
): Update {
    if (expectedSecretToken != null && secretTokenHeader != expectedSecretToken) {
        throw WbChatApiException(
            errorCode = 401,
            description = "Invalid X-Telegram-Bot-Api-Secret-Token header",
        )
    }
    return try {
        json.decodeFromString(Update.serializer(), body)
    } catch (e: Exception) {
        throw WbChatSerializationException("Failed to parse webhook Update: ${e.message}", e)
    }
}
