package ru.blackrandcrf.wbchat.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Выделение в тексте; `offset` и `length` считаются в единицах UTF-16.
 */
@Serializable
data class MessageEntity(
    val type: String,
    val offset: Int,
    val length: Int,
    val url: String? = null,
    @SerialName("custom_emoji_id") val customEmojiId: String? = null,
    val user: User? = null,
    val language: String? = null,
    @SerialName("unix_time") val unixTime: Long? = null,
    @SerialName("date_time_format") val dateTimeFormat: String? = null,
)

/**
 * Номер сообщения, сделанного копией.
 */
@Serializable
data class MessageId(
    @SerialName("message_id") val messageId: Long,
)

/**
 * Чьи слова несёт пересланное сообщение.
 */
@Serializable
data class MessageOrigin(
    val type: String,
    val date: Long,
    @SerialName("sender_user") val senderUser: User? = null,
    @SerialName("sender_user_name") val senderUserName: String? = null,
    @SerialName("sender_chat") val senderChat: Chat? = null,
    val chat: Chat? = null,
    @SerialName("message_id") val messageId: Long? = null,
    @SerialName("author_signature") val authorSignature: String? = null,
)

/**
 * Человек остановил черновик бота.
 */
@Serializable
data class MessageGenerationStopped(
    val chat: Chat,
    val from: User,
    @SerialName("draft_id") val draftId: Long,
    val date: Long,
)

/**
 * Реакция.
 */
@Serializable
data class ReactionType(
    val type: String,
    val emoji: String? = null,
    @SerialName("custom_emoji_id") val customEmojiId: String? = null,
) {
    companion object {
        fun emoji(emoji: String) = ReactionType(type = "emoji", emoji = emoji)
        fun customEmoji(customEmojiId: String) = ReactionType(type = "custom_emoji", customEmojiId = customEmojiId)
    }
}

/**
 * Реакция на сообщение.
 */
@Serializable
data class MessageReactionUpdated(
    val chat: Chat,
    @SerialName("message_id") val messageId: Long,
    val user: User,
    val date: Long,
    @SerialName("old_reaction") val oldReaction: List<ReactionType>,
    @SerialName("new_reaction") val newReaction: List<ReactionType>,
)

/**
 * Место.
 */
@Serializable
data class Location(
    val latitude: Double,
    val longitude: Double,
    @SerialName("horizontal_accuracy") val horizontalAccuracy: Double? = null,
    @SerialName("live_period") val livePeriod: Int? = null,
    val heading: Int? = null,
    @SerialName("proximity_alert_radius") val proximityAlertRadius: Int? = null,
)

/**
 * Место с названием и адресом.
 */
@Serializable
data class Venue(
    val location: Location,
    val title: String,
    val address: String,
)

/**
 * Контакт.
 */
@Serializable
data class Contact(
    @SerialName("phone_number") val phoneNumber: String,
    @SerialName("first_name") val firstName: String,
    @SerialName("user_id") val userId: Long? = null,
)

/**
 * Игра, исход которой выбросил сервис.
 */
@Serializable
data class Dice(
    val emoji: String,
    val value: Int,
)

/**
 * Ссылка.
 */
@Serializable
data class Link(
    val url: String,
)

/**
 * Сообщение, на которое отвечают.
 */
@Serializable
data class ReplyParameters(
    @SerialName("message_id") val messageId: Long,
    val quote: String? = null,
    @SerialName("quote_position") val quotePosition: Int? = null,
    @SerialName("checklist_task_id") val checklistTaskId: Int? = null,
)

/**
 * Как показывать предпросмотр ссылки.
 */
@Serializable
data class LinkPreviewOptions(
    @SerialName("is_disabled") val isDisabled: Boolean? = null,
    @SerialName("show_above_text") val showAboveText: Boolean? = null,
    val url: String? = null,
)

/**
 * Кому эфемерное сообщение.
 */
@Serializable
data class EphemeralMessageParameters(
    @SerialName("callback_query_id") val callbackQueryId: String? = null,
    @SerialName("receiver_user_id") val receiverUserId: Long? = null,
    @SerialName("replace_callback_query_message") val replaceCallbackQueryMessage: Boolean? = null,
)

/**
 * Сообщение.
 */
@Serializable
data class Message(
    @SerialName("message_id") val messageId: Long,
    val date: Long,
    val chat: Chat,
    @SerialName("ephemeral_message_id") val ephemeralMessageId: Long? = null,
    @SerialName("receiver_user") val receiverUser: User? = null,
    @SerialName("reply_to_ephemeral_message_id") val replyToEphemeralMessageId: Long? = null,
    @SerialName("replaced_message_id") val replacedMessageId: Long? = null,
    val from: User? = null,
    @SerialName("sender_chat") val senderChat: Chat? = null,
    @SerialName("is_automatic_forward") val isAutomaticForward: Boolean? = null,
    @SerialName("author_signature") val authorSignature: String? = null,
    @SerialName("reply_to_message") val replyToMessage: Message? = null,
    @SerialName("reply_to_checklist_task_id") val replyToChecklistTaskId: Int? = null,
    @SerialName("edit_date") val editDate: Long? = null,
    @SerialName("media_group_id") val mediaGroupId: String? = null,
    @SerialName("via_bot") val viaBot: User? = null,
    @SerialName("guest_bot_caller_user") val guestBotCallerUser: User? = null,
    @SerialName("guest_bot_caller_chat") val guestBotCallerChat: Chat? = null,
    @SerialName("guest_query_id") val guestQueryId: String? = null,
    @SerialName("has_protected_content") val hasProtectedContent: Boolean? = null,
    @SerialName("message_thread_id") val messageThreadId: Long? = null,
    @SerialName("is_topic_message") val isTopicMessage: Boolean? = null,
    @SerialName("sender_tag") val senderTag: String? = null,
    val text: String? = null,
    val entities: List<MessageEntity>? = null,
    val caption: String? = null,
    @SerialName("caption_entities") val captionEntities: List<MessageEntity>? = null,
    @SerialName("has_media_spoiler") val hasMediaSpoiler: Boolean? = null,
    val photo: List<PhotoSize>? = null,
    val video: Video? = null,
    val animation: Animation? = null,
    val document: Document? = null,
    val audio: Audio? = null,
    val voice: Voice? = null,
    @SerialName("video_note") val videoNote: VideoNote? = null,
    val sticker: Sticker? = null,
    val location: Location? = null,
    val venue: Venue? = null,
    val contact: Contact? = null,
    val poll: Poll? = null,
    val dice: Dice? = null,
    val game: Game? = null,
    val checklist: Checklist? = null,
    @SerialName("checklist_tasks_done") val checklistTasksDone: ChecklistTasksDone? = null,
    @SerialName("checklist_tasks_added") val checklistTasksAdded: ChecklistTasksAdded? = null,
    @SerialName("forward_origin") val forwardOrigin: MessageOrigin? = null,
    @SerialName("reply_markup") val replyMarkup: InlineKeyboardMarkup? = null,
    @SerialName("web_app_data") val webAppData: WebAppData? = null,
    @SerialName("managed_bot_created") val managedBotCreated: ManagedBotCreated? = null,
)
