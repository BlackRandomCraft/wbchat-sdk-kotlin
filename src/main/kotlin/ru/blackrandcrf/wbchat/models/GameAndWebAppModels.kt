package ru.blackrandcrf.wbchat.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Игра бота: карточка, которую написал сервис.
 */
@Serializable
data class Game(
    val title: String,
    val description: String,
    val photo: List<PhotoSize>,
)

/**
 * Место игрока на табло.
 */
@Serializable
data class GameHighScore(
    val position: Int,
    val user: User,
    val score: Int,
)

/**
 * Игра в данных запуска.
 */
@Serializable
data class LaunchGame(
    @SerialName("short_name") val shortName: String,
    @SerialName("message_id") val messageId: Long? = null,
    @SerialName("inline_message_id") val inlineMessageId: String? = null,
)

/**
 * Данные, которые страница бота отправила боту.
 */
@Serializable
data class WebAppData(
    val data: String,
    @SerialName("button_text") val buttonText: String,
)

/**
 * Ответ `answerWebAppQuery`.
 */
@Serializable
data class WebAppAnswer(
    @SerialName("inline_message_id") val inlineMessageId: String? = null,
)

/**
 * Ответ `answerGuestQuery`.
 */
@Serializable
data class SentGuestMessage(
    @SerialName("inline_message_id") val inlineMessageId: String,
)

/**
 * Человек в данных запуска.
 */
@Serializable
data class LaunchUser(
    val id: Long,
    @SerialName("is_bot") val isBot: Boolean,
    @SerialName("first_name") val firstName: String,
    val username: String? = null,
    @SerialName("allows_write_to_pm") val allowsWriteToPm: Boolean,
)

/**
 * Чат в данных запуска.
 */
@Serializable
data class LaunchChat(
    val id: Long,
    val type: String,
)

/**
 * Данные запуска страницы, проверенные ключом сервиса.
 */
@Serializable
data class WebAppInitData(
    val user: LaunchUser,
    @SerialName("auth_date") val authDate: Long,
    val chat: LaunchChat? = null,
    @SerialName("query_id") val queryId: String? = null,
    @SerialName("start_param") val startParam: String? = null,
    val game: LaunchGame? = null,
)

/**
 * Человек создал бота под управлением этого бота.
 */
@Serializable
data class ManagedBotCreated(
    val bot: User,
)

/**
 * Бот под управлением этого бота создан или изменился.
 */
@Serializable
data class ManagedBotUpdated(
    val user: User,
    val bot: User,
)
