package ru.blackrandcrf.wbchat

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import ru.blackrandcrf.wbchat.models.ChatAction
import ru.blackrandcrf.wbchat.models.DiceEmoji
import ru.blackrandcrf.wbchat.models.EditMessageResult
import ru.blackrandcrf.wbchat.models.EphemeralMessageParameters
import ru.blackrandcrf.wbchat.models.GameHighScore
import ru.blackrandcrf.wbchat.models.InlineKeyboardMarkup
import ru.blackrandcrf.wbchat.models.InputChecklist
import ru.blackrandcrf.wbchat.models.InputPollMedia
import ru.blackrandcrf.wbchat.models.InputPollOption
import ru.blackrandcrf.wbchat.models.LinkPreviewOptions
import ru.blackrandcrf.wbchat.models.Message
import ru.blackrandcrf.wbchat.models.MessageEntity
import ru.blackrandcrf.wbchat.models.MessageId
import ru.blackrandcrf.wbchat.models.ParseMode
import ru.blackrandcrf.wbchat.models.Poll
import ru.blackrandcrf.wbchat.models.ReactionType
import ru.blackrandcrf.wbchat.models.ReplyMarkup
import ru.blackrandcrf.wbchat.models.ReplyParameters

@Serializable
private data class SendMessageRequest(
    @SerialName("chat_id") val chatId: Long? = null,
    val text: String,
    @SerialName("parse_mode") val parseMode: String? = null,
    val entities: List<MessageEntity>? = null,
    @SerialName("link_preview_options") val linkPreviewOptions: LinkPreviewOptions? = null,
    @SerialName("disable_web_page_preview") val disableWebPagePreview: Boolean? = null,
    @SerialName("ephemeral_message_parameters") val ephemeralMessageParameters: EphemeralMessageParameters? = null,
    @SerialName("receiver_user_id") val receiverUserId: Long? = null,
    @SerialName("callback_query_id") val callbackQueryId: String? = null,
    @SerialName("request_key") val requestKey: String? = null,
    @SerialName("message_thread_id") val messageThreadId: Long? = null,
    @SerialName("reply_parameters") val replyParameters: ReplyParameters? = null,
    @SerialName("reply_to_message_id") val replyToMessageId: Long? = null,
    @SerialName("reply_markup") val replyMarkup: ReplyMarkup? = null,
    @SerialName("protect_content") val protectContent: Boolean? = null,
    @SerialName("disable_notification") val disableNotification: Boolean? = null,
)

@Serializable
private data class SendMessageDraftRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("draft_id") val draftId: Long,
    val text: String,
    @SerialName("parse_mode") val parseMode: String? = null,
    val entities: List<MessageEntity>? = null,
    @SerialName("can_stop") val canStop: Boolean? = null,
    @SerialName("keep_on_stop") val keepOnStop: Boolean? = null,
)

@Serializable
private data class SendChatActionRequest(
    @SerialName("chat_id") val chatId: Long,
    val action: String,
    @SerialName("message_thread_id") val messageThreadId: Long? = null,
)

@Serializable
private data class ForwardMessageRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("from_chat_id") val fromChatId: Long,
    @SerialName("message_id") val messageId: Long,
    @SerialName("message_thread_id") val messageThreadId: Long? = null,
    @SerialName("disable_notification") val disableNotification: Boolean? = null,
)

@Serializable
private data class ForwardMessagesRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("from_chat_id") val fromChatId: Long,
    @SerialName("message_ids") val messageIds: List<Long>,
    @SerialName("message_thread_id") val messageThreadId: Long? = null,
    @SerialName("disable_notification") val disableNotification: Boolean? = null,
)

@Serializable
private data class CopyMessageRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("from_chat_id") val fromChatId: Long,
    @SerialName("message_id") val messageId: Long,
    @SerialName("message_thread_id") val messageThreadId: Long? = null,
    @SerialName("disable_notification") val disableNotification: Boolean? = null,
    @SerialName("reply_markup") val replyMarkup: ReplyMarkup? = null,
    val caption: String? = null,
)

@Serializable
private data class CopyMessagesRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("from_chat_id") val fromChatId: Long,
    @SerialName("message_ids") val messageIds: List<Long>,
    @SerialName("message_thread_id") val messageThreadId: Long? = null,
    @SerialName("remove_caption") val removeCaption: Boolean? = null,
    @SerialName("disable_notification") val disableNotification: Boolean? = null,
)

@Serializable
private data class SendPollRequest(
    val question: String,
    @SerialName("question_parse_mode") val questionParseMode: String? = null,
    @SerialName("question_entities") val questionEntities: List<MessageEntity>? = null,
    val options: List<InputPollOption>,
    @SerialName("is_anonymous") val isAnonymous: Boolean? = null,
    val type: String? = null,
    @SerialName("allows_multiple_answers") val allowsMultipleAnswers: Boolean? = null,
    @SerialName("correct_option_ids") val correctOptionIds: List<Int>? = null,
    val explanation: String? = null,
    @SerialName("explanation_parse_mode") val explanationParseMode: String? = null,
    @SerialName("explanation_entities") val explanationEntities: List<MessageEntity>? = null,
    @SerialName("explanation_media") val explanationMedia: InputPollMedia? = null,
    @SerialName("open_period") val openPeriod: Int? = null,
    @SerialName("close_date") val closeDate: Long? = null,
    val description: String? = null,
    @SerialName("description_parse_mode") val descriptionParseMode: String? = null,
    @SerialName("description_entities") val descriptionEntities: List<MessageEntity>? = null,
    val media: InputPollMedia? = null,
    @SerialName("allows_revoting") val allowsRevoting: Boolean? = null,
    @SerialName("allow_adding_options") val allowAddingOptions: Boolean? = null,
    @SerialName("hide_results_until_closes") val hideResultsUntilCloses: Boolean? = null,
    @SerialName("shuffle_options") val shuffleOptions: Boolean? = null,
    @SerialName("members_only") val membersOnly: Boolean? = null,
    @SerialName("chat_id") val chatId: Long,
    @SerialName("message_thread_id") val messageThreadId: Long? = null,
    @SerialName("reply_parameters") val replyParameters: ReplyParameters? = null,
    @SerialName("reply_to_message_id") val replyToMessageId: Long? = null,
    @SerialName("reply_markup") val replyMarkup: ReplyMarkup? = null,
    @SerialName("protect_content") val protectContent: Boolean? = null,
    @SerialName("disable_notification") val disableNotification: Boolean? = null,
)

@Serializable
private data class StopPollRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("message_id") val messageId: Long,
    @SerialName("reply_markup") val replyMarkup: InlineKeyboardMarkup? = null,
)

@Serializable
private data class SetMessageReactionRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("message_id") val messageId: Long,
    val reaction: List<ReactionType>? = null,
    @SerialName("is_big") val isBig: Boolean? = null,
)

@Serializable
private data class EditMessageTextRequest(
    val text: String,
    @SerialName("parse_mode") val parseMode: String? = null,
    val entities: List<MessageEntity>? = null,
    @SerialName("link_preview_options") val linkPreviewOptions: LinkPreviewOptions? = null,
    @SerialName("disable_web_page_preview") val disableWebPagePreview: Boolean? = null,
    @SerialName("reply_markup") val replyMarkup: InlineKeyboardMarkup? = null,
    @SerialName("chat_id") val chatId: Long? = null,
    @SerialName("message_id") val messageId: Long? = null,
    @SerialName("inline_message_id") val inlineMessageId: String? = null,
)

@Serializable
private data class EditMessageCaptionRequest(
    @SerialName("reply_markup") val replyMarkup: InlineKeyboardMarkup? = null,
    val caption: String? = null,
    @SerialName("parse_mode") val parseMode: String? = null,
    @SerialName("caption_entities") val captionEntities: List<MessageEntity>? = null,
    @SerialName("chat_id") val chatId: Long? = null,
    @SerialName("message_id") val messageId: Long? = null,
    @SerialName("inline_message_id") val inlineMessageId: String? = null,
)

@Serializable
private data class DeleteMessageRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("message_id") val messageId: Long,
)

@Serializable
private data class DeleteMessagesRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("message_ids") val messageIds: List<Long>,
)

@Serializable
private data class SendLocationRequest(
    val latitude: Double,
    val longitude: Double,
    @SerialName("horizontal_accuracy") val horizontalAccuracy: Double? = null,
    @SerialName("live_period") val livePeriod: Int? = null,
    val heading: Int? = null,
    @SerialName("proximity_alert_radius") val proximityAlertRadius: Int? = null,
    @SerialName("chat_id") val chatId: Long,
    @SerialName("message_thread_id") val messageThreadId: Long? = null,
    @SerialName("reply_parameters") val replyParameters: ReplyParameters? = null,
    @SerialName("reply_to_message_id") val replyToMessageId: Long? = null,
    @SerialName("reply_markup") val replyMarkup: ReplyMarkup? = null,
    @SerialName("protect_content") val protectContent: Boolean? = null,
    @SerialName("disable_notification") val disableNotification: Boolean? = null,
)

@Serializable
private data class EditMessageLiveLocationRequest(
    @SerialName("chat_id") val chatId: Long? = null,
    @SerialName("message_id") val messageId: Long? = null,
    @SerialName("inline_message_id") val inlineMessageId: String? = null,
    val latitude: Double,
    val longitude: Double,
    @SerialName("horizontal_accuracy") val horizontalAccuracy: Double? = null,
    @SerialName("live_period") val livePeriod: Int? = null,
    val heading: Int? = null,
    @SerialName("proximity_alert_radius") val proximityAlertRadius: Int? = null,
    @SerialName("reply_markup") val replyMarkup: InlineKeyboardMarkup? = null,
)

@Serializable
private data class StopMessageLiveLocationRequest(
    @SerialName("chat_id") val chatId: Long? = null,
    @SerialName("message_id") val messageId: Long? = null,
    @SerialName("inline_message_id") val inlineMessageId: String? = null,
    @SerialName("reply_markup") val replyMarkup: InlineKeyboardMarkup? = null,
)

@Serializable
private data class SendDiceRequest(
    val emoji: String? = null,
    @SerialName("request_key") val requestKey: String? = null,
    @SerialName("chat_id") val chatId: Long,
    @SerialName("message_thread_id") val messageThreadId: Long? = null,
    @SerialName("reply_parameters") val replyParameters: ReplyParameters? = null,
    @SerialName("reply_to_message_id") val replyToMessageId: Long? = null,
    @SerialName("reply_markup") val replyMarkup: ReplyMarkup? = null,
    @SerialName("protect_content") val protectContent: Boolean? = null,
    @SerialName("disable_notification") val disableNotification: Boolean? = null,
)

@Serializable
private data class SendGameRequest(
    @SerialName("game_short_name") val gameShortName: String,
    @SerialName("request_key") val requestKey: String? = null,
    @SerialName("chat_id") val chatId: Long,
    @SerialName("message_thread_id") val messageThreadId: Long? = null,
    @SerialName("reply_parameters") val replyParameters: ReplyParameters? = null,
    @SerialName("reply_to_message_id") val replyToMessageId: Long? = null,
    @SerialName("reply_markup") val replyMarkup: ReplyMarkup? = null,
    @SerialName("protect_content") val protectContent: Boolean? = null,
    @SerialName("disable_notification") val disableNotification: Boolean? = null,
)

@Serializable
private data class SetGameScoreRequest(
    @SerialName("user_id") val userId: Long,
    val score: Int,
    val force: Boolean? = null,
    @SerialName("disable_edit_message") val disableEditMessage: Boolean? = null,
    @SerialName("chat_id") val chatId: Long? = null,
    @SerialName("message_id") val messageId: Long? = null,
    @SerialName("inline_message_id") val inlineMessageId: String? = null,
)

@Serializable
private data class GetGameHighScoresRequest(
    @SerialName("user_id") val userId: Long,
    @SerialName("chat_id") val chatId: Long? = null,
    @SerialName("message_id") val messageId: Long? = null,
    @SerialName("inline_message_id") val inlineMessageId: String? = null,
)

@Serializable
private data class SendChecklistRequest(
    val checklist: InputChecklist,
    @SerialName("chat_id") val chatId: Long,
    @SerialName("message_thread_id") val messageThreadId: Long? = null,
    @SerialName("reply_parameters") val replyParameters: ReplyParameters? = null,
    @SerialName("reply_to_message_id") val replyToMessageId: Long? = null,
    @SerialName("reply_markup") val replyMarkup: ReplyMarkup? = null,
    @SerialName("protect_content") val protectContent: Boolean? = null,
    @SerialName("disable_notification") val disableNotification: Boolean? = null,
)

@Serializable
private data class EditMessageChecklistRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("message_id") val messageId: Long,
    val checklist: InputChecklist,
    @SerialName("reply_markup") val replyMarkup: InlineKeyboardMarkup? = null,
)

@Serializable
private data class SendContactRequest(
    @SerialName("phone_number") val phoneNumber: String,
    @SerialName("first_name") val firstName: String,
    @SerialName("last_name") val lastName: String? = null,
    val vcard: String? = null,
    @SerialName("chat_id") val chatId: Long,
    @SerialName("message_thread_id") val messageThreadId: Long? = null,
    @SerialName("reply_parameters") val replyParameters: ReplyParameters? = null,
    @SerialName("reply_to_message_id") val replyToMessageId: Long? = null,
    @SerialName("reply_markup") val replyMarkup: ReplyMarkup? = null,
    @SerialName("protect_content") val protectContent: Boolean? = null,
    @SerialName("disable_notification") val disableNotification: Boolean? = null,
)

@Serializable
private data class SendVenueRequest(
    val latitude: Double,
    val longitude: Double,
    val title: String,
    val address: String? = null,
    @SerialName("foursquare_id") val foursquareId: String? = null,
    @SerialName("foursquare_type") val foursquareType: String? = null,
    @SerialName("google_place_id") val googlePlaceId: String? = null,
    @SerialName("google_place_type") val googlePlaceType: String? = null,
    @SerialName("chat_id") val chatId: Long,
    @SerialName("message_thread_id") val messageThreadId: Long? = null,
    @SerialName("reply_parameters") val replyParameters: ReplyParameters? = null,
    @SerialName("reply_to_message_id") val replyToMessageId: Long? = null,
    @SerialName("reply_markup") val replyMarkup: ReplyMarkup? = null,
    @SerialName("protect_content") val protectContent: Boolean? = null,
    @SerialName("disable_notification") val disableNotification: Boolean? = null,
)

@Serializable
private data class EditEphemeralMessageTextRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("receiver_user_id") val receiverUserId: Long,
    @SerialName("ephemeral_message_id") val ephemeralMessageId: Long,
    val text: String,
    @SerialName("parse_mode") val parseMode: String? = null,
    val entities: List<MessageEntity>? = null,
    @SerialName("reply_markup") val replyMarkup: InlineKeyboardMarkup? = null,
    @SerialName("request_key") val requestKey: String? = null,
)

@Serializable
private data class EditEphemeralMessageReplyMarkupRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("receiver_user_id") val receiverUserId: Long,
    @SerialName("ephemeral_message_id") val ephemeralMessageId: Long,
    @SerialName("reply_markup") val replyMarkup: InlineKeyboardMarkup? = null,
    @SerialName("request_key") val requestKey: String? = null,
)

@Serializable
private data class DeleteEphemeralMessageRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("receiver_user_id") val receiverUserId: Long,
    @SerialName("ephemeral_message_id") val ephemeralMessageId: Long,
    @SerialName("request_key") val requestKey: String? = null,
)

/** Отправляет текст (`sendMessage`). */
suspend fun WbChatClient.sendMessage(
    chatId: Long? = null,
    text: String,
    parseMode: ParseMode? = null,
    entities: List<MessageEntity>? = null,
    linkPreviewOptions: LinkPreviewOptions? = null,
    disableWebPagePreview: Boolean? = null,
    ephemeralMessageParameters: EphemeralMessageParameters? = null,
    receiverUserId: Long? = null,
    callbackQueryId: String? = null,
    requestKey: String? = null,
    messageThreadId: Long? = null,
    replyParameters: ReplyParameters? = null,
    replyToMessageId: Long? = null,
    replyMarkup: ReplyMarkup? = null,
    protectContent: Boolean? = null,
    disableNotification: Boolean? = null,
): Message = postJson(
    "sendMessage",
    SendMessageRequest(
        chatId = chatId,
        text = text,
        parseMode = parseMode?.value,
        entities = entities,
        linkPreviewOptions = linkPreviewOptions,
        disableWebPagePreview = disableWebPagePreview,
        ephemeralMessageParameters = ephemeralMessageParameters,
        receiverUserId = receiverUserId,
        callbackQueryId = callbackQueryId,
        requestKey = requestKey,
        messageThreadId = messageThreadId,
        replyParameters = replyParameters,
        replyToMessageId = replyToMessageId,
        replyMarkup = replyMarkup,
        protectContent = protectContent,
        disableNotification = disableNotification,
    ),
)

/** Показывает набираемый ответ черновиком (`sendMessageDraft`). */
suspend fun WbChatClient.sendMessageDraft(
    chatId: Long,
    draftId: Long,
    text: String,
    parseMode: ParseMode? = null,
    entities: List<MessageEntity>? = null,
    canStop: Boolean? = null,
    keepOnStop: Boolean? = null,
): Boolean = postJson(
    "sendMessageDraft",
    SendMessageDraftRequest(
        chatId = chatId,
        draftId = draftId,
        text = text,
        parseMode = parseMode?.value,
        entities = entities,
        canStop = canStop,
        keepOnStop = keepOnStop,
    ),
)

/** Показывает, что бот делает: «печатает», «отправляет файл» и прочее (`sendChatAction`). */
suspend fun WbChatClient.sendChatAction(
    chatId: Long,
    action: ChatAction,
    messageThreadId: Long? = null,
): Boolean = postJson(
    "sendChatAction",
    SendChatActionRequest(chatId = chatId, action = action.value, messageThreadId = messageThreadId),
)

/** Пересылает сообщение, которое бот может прочитать (`forwardMessage`). */
suspend fun WbChatClient.forwardMessage(
    chatId: Long,
    fromChatId: Long,
    messageId: Long,
    messageThreadId: Long? = null,
    disableNotification: Boolean? = null,
): Message = postJson(
    "forwardMessage",
    ForwardMessageRequest(
        chatId = chatId,
        fromChatId = fromChatId,
        messageId = messageId,
        messageThreadId = messageThreadId,
        disableNotification = disableNotification,
    ),
)

/** Пересылает до 100 сообщений (`forwardMessages`). */
suspend fun WbChatClient.forwardMessages(
    chatId: Long,
    fromChatId: Long,
    messageIds: List<Long>,
    messageThreadId: Long? = null,
    disableNotification: Boolean? = null,
): List<MessageId> = postJson(
    "forwardMessages",
    ForwardMessagesRequest(
        chatId = chatId,
        fromChatId = fromChatId,
        messageIds = messageIds,
        messageThreadId = messageThreadId,
        disableNotification = disableNotification,
    ),
)

/** Копирует сообщение (`copyMessage`). */
suspend fun WbChatClient.copyMessage(
    chatId: Long,
    fromChatId: Long,
    messageId: Long,
    messageThreadId: Long? = null,
    disableNotification: Boolean? = null,
    replyMarkup: ReplyMarkup? = null,
    caption: String? = null,
): MessageId = postJson(
    "copyMessage",
    CopyMessageRequest(
        chatId = chatId,
        fromChatId = fromChatId,
        messageId = messageId,
        messageThreadId = messageThreadId,
        disableNotification = disableNotification,
        replyMarkup = replyMarkup,
        caption = caption,
    ),
)

/** Копирует до 100 сообщений (`copyMessages`). */
suspend fun WbChatClient.copyMessages(
    chatId: Long,
    fromChatId: Long,
    messageIds: List<Long>,
    messageThreadId: Long? = null,
    removeCaption: Boolean? = null,
    disableNotification: Boolean? = null,
): List<MessageId> = postJson(
    "copyMessages",
    CopyMessagesRequest(
        chatId = chatId,
        fromChatId = fromChatId,
        messageIds = messageIds,
        messageThreadId = messageThreadId,
        removeCaption = removeCaption,
        disableNotification = disableNotification,
    ),
)

/** Отправляет опрос или викторину (`sendPoll`). */
suspend fun WbChatClient.sendPoll(
    chatId: Long,
    question: String,
    options: List<InputPollOption>,
    questionParseMode: ParseMode? = null,
    questionEntities: List<MessageEntity>? = null,
    isAnonymous: Boolean? = null,
    type: String? = null,
    allowsMultipleAnswers: Boolean? = null,
    correctOptionIds: List<Int>? = null,
    explanation: String? = null,
    explanationParseMode: ParseMode? = null,
    explanationEntities: List<MessageEntity>? = null,
    explanationMedia: InputPollMedia? = null,
    openPeriod: Int? = null,
    closeDate: Long? = null,
    description: String? = null,
    descriptionParseMode: ParseMode? = null,
    descriptionEntities: List<MessageEntity>? = null,
    media: InputPollMedia? = null,
    allowsRevoting: Boolean? = null,
    allowAddingOptions: Boolean? = null,
    hideResultsUntilCloses: Boolean? = null,
    shuffleOptions: Boolean? = null,
    membersOnly: Boolean? = null,
    messageThreadId: Long? = null,
    replyParameters: ReplyParameters? = null,
    replyToMessageId: Long? = null,
    replyMarkup: ReplyMarkup? = null,
    protectContent: Boolean? = null,
    disableNotification: Boolean? = null,
): Message = postJson(
    "sendPoll",
    SendPollRequest(
        question = question,
        questionParseMode = questionParseMode?.value,
        questionEntities = questionEntities,
        options = options,
        isAnonymous = isAnonymous,
        type = type,
        allowsMultipleAnswers = allowsMultipleAnswers,
        correctOptionIds = correctOptionIds,
        explanation = explanation,
        explanationParseMode = explanationParseMode?.value,
        explanationEntities = explanationEntities,
        explanationMedia = explanationMedia,
        openPeriod = openPeriod,
        closeDate = closeDate,
        description = description,
        descriptionParseMode = descriptionParseMode?.value,
        descriptionEntities = descriptionEntities,
        media = media,
        allowsRevoting = allowsRevoting,
        allowAddingOptions = allowAddingOptions,
        hideResultsUntilCloses = hideResultsUntilCloses,
        shuffleOptions = shuffleOptions,
        membersOnly = membersOnly,
        chatId = chatId,
        messageThreadId = messageThreadId,
        replyParameters = replyParameters,
        replyToMessageId = replyToMessageId,
        replyMarkup = replyMarkup,
        protectContent = protectContent,
        disableNotification = disableNotification,
    ),
)

/** Закрывает опрос бота (`stopPoll`). */
suspend fun WbChatClient.stopPoll(
    chatId: Long,
    messageId: Long,
    replyMarkup: InlineKeyboardMarkup? = null,
): Poll = postJson(
    "stopPoll",
    StopPollRequest(chatId = chatId, messageId = messageId, replyMarkup = replyMarkup),
)

/** Ставит реакции бота на сообщение (`setMessageReaction`). */
suspend fun WbChatClient.setMessageReaction(
    chatId: Long,
    messageId: Long,
    reaction: List<ReactionType>? = null,
    isBig: Boolean? = null,
): Boolean = postJson(
    "setMessageReaction",
    SetMessageReactionRequest(chatId = chatId, messageId = messageId, reaction = reaction, isBig = isBig),
)

/** Меняет текст сообщения (`editMessageText`). */
suspend fun WbChatClient.editMessageText(
    text: String,
    chatId: Long? = null,
    messageId: Long? = null,
    inlineMessageId: String? = null,
    parseMode: ParseMode? = null,
    entities: List<MessageEntity>? = null,
    linkPreviewOptions: LinkPreviewOptions? = null,
    disableWebPagePreview: Boolean? = null,
    replyMarkup: InlineKeyboardMarkup? = null,
): EditMessageResult = postJson(
    "editMessageText",
    EditMessageTextRequest(
        text = text,
        parseMode = parseMode?.value,
        entities = entities,
        linkPreviewOptions = linkPreviewOptions,
        disableWebPagePreview = disableWebPagePreview,
        replyMarkup = replyMarkup,
        chatId = chatId,
        messageId = messageId,
        inlineMessageId = inlineMessageId,
    ),
)

/** Меняет подпись к файлу (`editMessageCaption`). */
suspend fun WbChatClient.editMessageCaption(
    caption: String? = null,
    chatId: Long? = null,
    messageId: Long? = null,
    inlineMessageId: String? = null,
    parseMode: ParseMode? = null,
    captionEntities: List<MessageEntity>? = null,
    replyMarkup: InlineKeyboardMarkup? = null,
): EditMessageResult = postJson(
    "editMessageCaption",
    EditMessageCaptionRequest(
        replyMarkup = replyMarkup,
        caption = caption,
        parseMode = parseMode?.value,
        captionEntities = captionEntities,
        chatId = chatId,
        messageId = messageId,
        inlineMessageId = inlineMessageId,
    ),
)

/** Удаляет сообщение (`deleteMessage`). */
suspend fun WbChatClient.deleteMessage(
    chatId: Long,
    messageId: Long,
): Boolean = postJson("deleteMessage", DeleteMessageRequest(chatId = chatId, messageId = messageId))

/** Удаляет до 100 сообщений (`deleteMessages`). */
suspend fun WbChatClient.deleteMessages(
    chatId: Long,
    messageIds: List<Long>,
): Boolean = postJson("deleteMessages", DeleteMessagesRequest(chatId = chatId, messageIds = messageIds))

/** Отправляет место или делится им в реальном времени (`sendLocation`). */
suspend fun WbChatClient.sendLocation(
    chatId: Long,
    latitude: Double,
    longitude: Double,
    horizontalAccuracy: Double? = null,
    livePeriod: Int? = null,
    heading: Int? = null,
    proximityAlertRadius: Int? = null,
    messageThreadId: Long? = null,
    replyParameters: ReplyParameters? = null,
    replyToMessageId: Long? = null,
    replyMarkup: ReplyMarkup? = null,
    protectContent: Boolean? = null,
    disableNotification: Boolean? = null,
): Message = postJson(
    "sendLocation",
    SendLocationRequest(
        latitude = latitude,
        longitude = longitude,
        horizontalAccuracy = horizontalAccuracy,
        livePeriod = livePeriod,
        heading = heading,
        proximityAlertRadius = proximityAlertRadius,
        chatId = chatId,
        messageThreadId = messageThreadId,
        replyParameters = replyParameters,
        replyToMessageId = replyToMessageId,
        replyMarkup = replyMarkup,
        protectContent = protectContent,
        disableNotification = disableNotification,
    ),
)

/** Обновляет место в реальном времени (`editMessageLiveLocation`). */
suspend fun WbChatClient.editMessageLiveLocation(
    latitude: Double,
    longitude: Double,
    chatId: Long? = null,
    messageId: Long? = null,
    inlineMessageId: String? = null,
    horizontalAccuracy: Double? = null,
    livePeriod: Int? = null,
    heading: Int? = null,
    proximityAlertRadius: Int? = null,
    replyMarkup: InlineKeyboardMarkup? = null,
): Message = postJson(
    "editMessageLiveLocation",
    EditMessageLiveLocationRequest(
        chatId = chatId,
        messageId = messageId,
        inlineMessageId = inlineMessageId,
        latitude = latitude,
        longitude = longitude,
        horizontalAccuracy = horizontalAccuracy,
        livePeriod = livePeriod,
        heading = heading,
        proximityAlertRadius = proximityAlertRadius,
        replyMarkup = replyMarkup,
    ),
)

/** Останавливает место в реальном времени (`stopMessageLiveLocation`). */
suspend fun WbChatClient.stopMessageLiveLocation(
    chatId: Long? = null,
    messageId: Long? = null,
    inlineMessageId: String? = null,
    replyMarkup: InlineKeyboardMarkup? = null,
): Message = postJson(
    "stopMessageLiveLocation",
    StopMessageLiveLocationRequest(
        chatId = chatId,
        messageId = messageId,
        inlineMessageId = inlineMessageId,
        replyMarkup = replyMarkup,
    ),
)

/** Отправляет игру, исход которой выбрасывает сервис (`sendDice`). */
suspend fun WbChatClient.sendDice(
    chatId: Long,
    emoji: DiceEmoji? = null,
    requestKey: String? = null,
    messageThreadId: Long? = null,
    replyParameters: ReplyParameters? = null,
    replyToMessageId: Long? = null,
    replyMarkup: ReplyMarkup? = null,
    protectContent: Boolean? = null,
    disableNotification: Boolean? = null,
): Message = postJson(
    "sendDice",
    SendDiceRequest(
        emoji = emoji?.value,
        requestKey = requestKey,
        chatId = chatId,
        messageThreadId = messageThreadId,
        replyParameters = replyParameters,
        replyToMessageId = replyToMessageId,
        replyMarkup = replyMarkup,
        protectContent = protectContent,
        disableNotification = disableNotification,
    ),
)

/** Отправляет игру бота (`sendGame`). */
suspend fun WbChatClient.sendGame(
    chatId: Long,
    gameShortName: String,
    requestKey: String? = null,
    messageThreadId: Long? = null,
    replyParameters: ReplyParameters? = null,
    replyToMessageId: Long? = null,
    replyMarkup: ReplyMarkup? = null,
    protectContent: Boolean? = null,
    disableNotification: Boolean? = null,
): Message = postJson(
    "sendGame",
    SendGameRequest(
        gameShortName = gameShortName,
        requestKey = requestKey,
        chatId = chatId,
        messageThreadId = messageThreadId,
        replyParameters = replyParameters,
        replyToMessageId = replyToMessageId,
        replyMarkup = replyMarkup,
        protectContent = protectContent,
        disableNotification = disableNotification,
    ),
)

/** Задаёт очки игрока в игре (`setGameScore`). */
suspend fun WbChatClient.setGameScore(
    userId: Long,
    score: Int,
    force: Boolean? = null,
    disableEditMessage: Boolean? = null,
    chatId: Long? = null,
    messageId: Long? = null,
    inlineMessageId: String? = null,
): EditMessageResult = postJson(
    "setGameScore",
    SetGameScoreRequest(
        userId = userId,
        score = score,
        force = force,
        disableEditMessage = disableEditMessage,
        chatId = chatId,
        messageId = messageId,
        inlineMessageId = inlineMessageId,
    ),
)

/** Очки вокруг игрока и три лучших (`getGameHighScores`). */
suspend fun WbChatClient.getGameHighScores(
    userId: Long,
    chatId: Long? = null,
    messageId: Long? = null,
    inlineMessageId: String? = null,
): List<GameHighScore> = postJson(
    "getGameHighScores",
    GetGameHighScoresRequest(
        userId = userId,
        chatId = chatId,
        messageId = messageId,
        inlineMessageId = inlineMessageId,
    ),
)

/** Отправляет список задач (`sendChecklist`). */
suspend fun WbChatClient.sendChecklist(
    chatId: Long,
    checklist: InputChecklist,
    messageThreadId: Long? = null,
    replyParameters: ReplyParameters? = null,
    replyToMessageId: Long? = null,
    replyMarkup: ReplyMarkup? = null,
    protectContent: Boolean? = null,
    disableNotification: Boolean? = null,
): Message = postJson(
    "sendChecklist",
    SendChecklistRequest(
        checklist = checklist,
        chatId = chatId,
        messageThreadId = messageThreadId,
        replyParameters = replyParameters,
        replyToMessageId = replyToMessageId,
        replyMarkup = replyMarkup,
        protectContent = protectContent,
        disableNotification = disableNotification,
    ),
)

/** Заменяет список задач бота (`editMessageChecklist`). */
suspend fun WbChatClient.editMessageChecklist(
    chatId: Long,
    messageId: Long,
    checklist: InputChecklist,
    replyMarkup: InlineKeyboardMarkup? = null,
): Message = postJson(
    "editMessageChecklist",
    EditMessageChecklistRequest(
        chatId = chatId,
        messageId = messageId,
        checklist = checklist,
        replyMarkup = replyMarkup,
    ),
)

/** Отправляет контакт (`sendContact`). */
suspend fun WbChatClient.sendContact(
    chatId: Long,
    phoneNumber: String,
    firstName: String,
    lastName: String? = null,
    vcard: String? = null,
    messageThreadId: Long? = null,
    replyParameters: ReplyParameters? = null,
    replyToMessageId: Long? = null,
    replyMarkup: ReplyMarkup? = null,
    protectContent: Boolean? = null,
    disableNotification: Boolean? = null,
): Message = postJson(
    "sendContact",
    SendContactRequest(
        phoneNumber = phoneNumber,
        firstName = firstName,
        lastName = lastName,
        vcard = vcard,
        chatId = chatId,
        messageThreadId = messageThreadId,
        replyParameters = replyParameters,
        replyToMessageId = replyToMessageId,
        replyMarkup = replyMarkup,
        protectContent = protectContent,
        disableNotification = disableNotification,
    ),
)

/** Отправляет место с названием и адресом (`sendVenue`). */
suspend fun WbChatClient.sendVenue(
    chatId: Long,
    latitude: Double,
    longitude: Double,
    title: String,
    address: String? = null,
    foursquareId: String? = null,
    foursquareType: String? = null,
    googlePlaceId: String? = null,
    googlePlaceType: String? = null,
    messageThreadId: Long? = null,
    replyParameters: ReplyParameters? = null,
    replyToMessageId: Long? = null,
    replyMarkup: ReplyMarkup? = null,
    protectContent: Boolean? = null,
    disableNotification: Boolean? = null,
): Message = postJson(
    "sendVenue",
    SendVenueRequest(
        latitude = latitude,
        longitude = longitude,
        title = title,
        address = address,
        foursquareId = foursquareId,
        foursquareType = foursquareType,
        googlePlaceId = googlePlaceId,
        googlePlaceType = googlePlaceType,
        chatId = chatId,
        messageThreadId = messageThreadId,
        replyParameters = replyParameters,
        replyToMessageId = replyToMessageId,
        replyMarkup = replyMarkup,
        protectContent = protectContent,
        disableNotification = disableNotification,
    ),
)

/** Меняет текст эфемерного сообщения бота (`editEphemeralMessageText`). */
suspend fun WbChatClient.editEphemeralMessageText(
    chatId: Long,
    receiverUserId: Long,
    ephemeralMessageId: Long,
    text: String,
    parseMode: ParseMode? = null,
    entities: List<MessageEntity>? = null,
    replyMarkup: InlineKeyboardMarkup? = null,
    requestKey: String? = null,
): Boolean = postJson(
    "editEphemeralMessageText",
    EditEphemeralMessageTextRequest(
        chatId = chatId,
        receiverUserId = receiverUserId,
        ephemeralMessageId = ephemeralMessageId,
        text = text,
        parseMode = parseMode?.value,
        entities = entities,
        replyMarkup = replyMarkup,
        requestKey = requestKey,
    ),
)

/** Меняет кнопки эфемерного сообщения бота (`editEphemeralMessageReplyMarkup`). */
suspend fun WbChatClient.editEphemeralMessageReplyMarkup(
    chatId: Long,
    receiverUserId: Long,
    ephemeralMessageId: Long,
    replyMarkup: InlineKeyboardMarkup? = null,
    requestKey: String? = null,
): Boolean = postJson(
    "editEphemeralMessageReplyMarkup",
    EditEphemeralMessageReplyMarkupRequest(
        chatId = chatId,
        receiverUserId = receiverUserId,
        ephemeralMessageId = ephemeralMessageId,
        replyMarkup = replyMarkup,
        requestKey = requestKey,
    ),
)

/** Убирает эфемерное сообщение бота (`deleteEphemeralMessage`). */
suspend fun WbChatClient.deleteEphemeralMessage(
    chatId: Long,
    receiverUserId: Long,
    ephemeralMessageId: Long,
    requestKey: String? = null,
): Boolean = postJson(
    "deleteEphemeralMessage",
    DeleteEphemeralMessageRequest(
        chatId = chatId,
        receiverUserId = receiverUserId,
        ephemeralMessageId = ephemeralMessageId,
        requestKey = requestKey,
    ),
)
