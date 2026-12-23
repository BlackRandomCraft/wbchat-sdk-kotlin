package ru.blackrandcrf.wbchat

/**
 * Базовое исключение WB Chat SDK.
 */
sealed class WbChatException(
    message: String,
    cause: Throwable? = null,
) : RuntimeException(message, cause)

/**
 * Ошибка, возвращённая сервером WB Chat API (`ok = false`).
 *
 * @property errorCode Код ошибки (совпадает с HTTP-статусом: 400, 401, 403, 404, 409, 413, 429, 500, 502).
 * @property description Описание ошибки от сервиса.
 * @property retryAfter Секунд до повтора (при коде 429).
 * @property httpStatus Фактический HTTP-статус ответа.
 */
class WbChatApiException(
    val errorCode: Int,
    val description: String,
    val retryAfter: Int? = null,
    val httpStatus: Int = errorCode,
) : WbChatException(
    buildString {
        append("WB Chat API error ").append(errorCode).append(": ").append(description)
        if (retryAfter != null) {
            append(" (retry_after=").append(retryAfter).append("s)")
        }
    }
) {
    val isBadRequest: Boolean get() = errorCode == 400
    val isUnauthorized: Boolean get() = errorCode == 401
    val isForbidden: Boolean get() = errorCode == 403
    val isNotFound: Boolean get() = errorCode == 404
    val isConflict: Boolean get() = errorCode == 409
    val isPayloadTooLarge: Boolean get() = errorCode == 413
    val isRateLimited: Boolean get() = errorCode == 429
    val isServerError: Boolean get() = errorCode >= 500
}

/**
 * Сетевая или транспортная ошибка при обращении к WB Chat API.
 */
class WbChatNetworkException(
    message: String,
    cause: Throwable? = null,
) : WbChatException(message, cause)

/**
 * Ошибка сериализации или разбора ответа WB Chat API.
 */
class WbChatSerializationException(
    message: String,
    cause: Throwable? = null,
) : WbChatException(message, cause)
