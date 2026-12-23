package ru.blackrandcrf.wbchat

/**
 * Конфигурация клиента WB Chat Bot API.
 *
 * @property token Токен бота, выданный `@robot`.
 * @property baseUrl Базовый URL API (по умолчанию `https://chat.wb.ru/v3/api`).
 * @property connectTimeoutMs Таймаут установки соединения в миллисекундах.
 * @property requestTimeoutMs Таймаут HTTP-запроса в миллисекундах (для long polling `getUpdates` рекомендуется > 50 000 мс).
 * @property maxRetriesOn429 Максимальное количество автоматических повторов при HTTP 429 (с учётом `retry_after`).
 */
data class WbChatConfig(
    val token: String,
    val baseUrl: String = DEFAULT_BASE_URL,
    val connectTimeoutMs: Long = 10_000L,
    val requestTimeoutMs: Long = 65_000L,
    val maxRetriesOn429: Int = 0,
) {
    init {
        require(token.isNotBlank()) { "Bot token must not be blank" }
        require(baseUrl.isNotBlank()) { "Base URL must not be blank" }
    }

    companion object {
        const val DEFAULT_BASE_URL = "https://chat.wb.ru/v3/api"
    }
}
