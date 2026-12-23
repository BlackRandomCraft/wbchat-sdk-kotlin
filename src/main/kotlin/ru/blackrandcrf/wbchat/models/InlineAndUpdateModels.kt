package ru.blackrandcrf.wbchat.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Нажатие кнопки.
 */
@Serializable
data class CallbackQuery(
    val id: String,
    val from: User,
    val message: Message? = null,
    @SerialName("inline_message_id") val inlineMessageId: String? = null,
    @SerialName("chat_instance") val chatInstance: String,
    val data: String,
)

/**
 * Запрос вида `@бот текст`.
 */
@Serializable
data class InlineQuery(
    val id: String,
    val from: User,
    val query: String,
    val offset: String,
    @SerialName("chat_type") val chatType: String? = null,
)

/**
 * Выбранный результат inline-запроса.
 */
@Serializable
data class ChosenInlineResult(
    @SerialName("result_id") val resultId: String,
    val from: User,
    val query: String,
    @SerialName("inline_message_id") val inlineMessageId: String? = null,
)

/**
 * Текст, который отправится при выборе результата inline-запроса.
 */
@Serializable
data class InputTextMessageContent(
    @SerialName("message_text") val messageText: String,
    @SerialName("parse_mode") val parseMode: String? = null,
    val entities: List<MessageEntity>? = null,
)

/**
 * Результат inline-запроса.
 */
@Serializable
data class InlineQueryResult(
    val type: String,
    val id: String,
    val title: String? = null,
    val description: String? = null,
    @SerialName("input_message_content") val inputMessageContent: InputTextMessageContent? = null,
    @SerialName("reply_markup") val replyMarkup: InlineKeyboardMarkup? = null,
    val caption: String? = null,
    @SerialName("parse_mode") val parseMode: String? = null,
    @SerialName("caption_entities") val captionEntities: List<MessageEntity>? = null,
    @SerialName("mime_type") val mimeType: String? = null,
    @SerialName("photo_file_id") val photoFileId: String? = null,
    @SerialName("photo_url") val photoUrl: String? = null,
    @SerialName("sticker_file_id") val stickerFileId: String? = null,
    @SerialName("game_short_name") val gameShortName: String? = null,
    @SerialName("mpeg4_file_id") val mpeg4FileId: String? = null,
    @SerialName("mpeg4_url") val mpeg4Url: String? = null,
)

/**
 * Кнопка над результатами inline-запроса.
 */
@Serializable
data class InlineQueryResultsButton(
    val text: String,
    @SerialName("start_parameter") val startParameter: String? = null,
)

/**
 * Состояние вебхука.
 */
@Serializable
data class WebhookInfo(
    val url: String,
    @SerialName("allowed_updates") val allowedUpdates: List<String>? = null,
    @SerialName("has_custom_certificate") val hasCustomCertificate: Boolean,
    @SerialName("pending_update_count") val pendingUpdateCount: Int,
    @SerialName("max_connections") val maxConnections: Int? = null,
    @SerialName("last_error_date") val lastErrorDate: Long? = null,
    @SerialName("last_error_message") val lastErrorMessage: String? = null,
)

/**
 * Обновление: его номер и ровно одно из полей-видов.
 */
@Serializable
data class Update(
    @SerialName("update_id") val updateId: Long,
    val message: Message? = null,
    @SerialName("edited_message") val editedMessage: Message? = null,
    @SerialName("channel_post") val channelPost: Message? = null,
    @SerialName("edited_channel_post") val editedChannelPost: Message? = null,
    @SerialName("callback_query") val callbackQuery: CallbackQuery? = null,
    @SerialName("my_chat_member") val myChatMember: ChatMemberUpdated? = null,
    @SerialName("message_reaction") val messageReaction: MessageReactionUpdated? = null,
    @SerialName("inline_query") val inlineQuery: InlineQuery? = null,
    @SerialName("chosen_inline_result") val chosenInlineResult: ChosenInlineResult? = null,
    @SerialName("chat_member") val chatMember: ChatMemberUpdated? = null,
    @SerialName("chat_join_request") val chatJoinRequest: ChatJoinRequest? = null,
    val poll: Poll? = null,
    @SerialName("poll_answer") val pollAnswer: PollAnswer? = null,
    @SerialName("stopped_message_generation") val stoppedMessageGeneration: MessageGenerationStopped? = null,
    @SerialName("guest_message") val guestMessage: Message? = null,
    @SerialName("managed_bot") val managedBot: ManagedBotUpdated? = null,
)
