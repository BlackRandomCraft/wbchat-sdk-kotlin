package ru.blackrandcrf.wbchat.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Обёртка ответа WB Chat Bot API.
 */
@Serializable
data class ApiResponse<T>(
    val ok: Boolean,
    val result: T? = null,
    @SerialName("error_code") val errorCode: Int? = null,
    val description: String? = null,
    val parameters: FailureParameters? = null,
)

/**
 * Дополнительные параметры ошибки (например, `retry_after` при 429).
 */
@Serializable
data class FailureParameters(
    @SerialName("retry_after") val retryAfter: Int? = null,
)

/**
 * Ответ с ошибкой (`ok = false`).
 */
@Serializable
data class Failure(
    val ok: Boolean = false,
    @SerialName("error_code") val errorCode: Int,
    val description: String,
    val parameters: FailureParameters? = null,
)
