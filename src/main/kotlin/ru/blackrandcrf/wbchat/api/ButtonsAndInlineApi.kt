package ru.blackrandcrf.wbchat

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import ru.blackrandcrf.wbchat.models.EditMessageResult
import ru.blackrandcrf.wbchat.models.InlineKeyboardMarkup
import ru.blackrandcrf.wbchat.models.InlineQueryResult
import ru.blackrandcrf.wbchat.models.InlineQueryResultsButton
import ru.blackrandcrf.wbchat.models.SentGuestMessage
import ru.blackrandcrf.wbchat.models.WebAppAnswer
import ru.blackrandcrf.wbchat.models.WebAppInitData

@Serializable
private data class EditMessageReplyMarkupRequest(
    @SerialName("reply_markup") val replyMarkup: InlineKeyboardMarkup? = null,
    @SerialName("chat_id") val chatId: Long? = null,
    @SerialName("message_id") val messageId: Long? = null,
    @SerialName("inline_message_id") val inlineMessageId: String? = null,
)

@Serializable
private data class AnswerCallbackQueryRequest(
    @SerialName("callback_query_id") val callbackQueryId: String,
    val text: String? = null,
    @SerialName("show_alert") val showAlert: Boolean? = null,
    val url: String? = null,
    @SerialName("cache_time") val cacheTime: Int? = null,
)

@Serializable
private data class AnswerInlineQueryRequest(
    @SerialName("inline_query_id") val inlineQueryId: String,
    val results: List<InlineQueryResult>,
    @SerialName("next_offset") val nextOffset: String? = null,
    @SerialName("cache_time") val cacheTime: Int? = null,
    @SerialName("is_personal") val isPersonal: Boolean? = null,
    val button: InlineQueryResultsButton? = null,
    @SerialName("switch_pm_text") val switchPmText: String? = null,
    @SerialName("switch_pm_parameter") val switchPmParameter: String? = null,
)

@Serializable
private data class AnswerWebAppQueryRequest(
    @SerialName("web_app_query_id") val webAppQueryId: String,
    val result: InlineQueryResult,
)

@Serializable
private data class AnswerGuestQueryRequest(
    @SerialName("guest_query_id") val guestQueryId: String,
    val result: InlineQueryResult,
)

@Serializable
private data class GetLaunchUserRequest(
    @SerialName("launch_data") val launchData: String,
)

/** Меняет или убирает кнопки под сообщением (`editMessageReplyMarkup`). */
suspend fun WbChatClient.editMessageReplyMarkup(
    replyMarkup: InlineKeyboardMarkup? = null,
    chatId: Long? = null,
    messageId: Long? = null,
    inlineMessageId: String? = null,
): EditMessageResult = postJson(
    "editMessageReplyMarkup",
    EditMessageReplyMarkupRequest(
        replyMarkup = replyMarkup,
        chatId = chatId,
        messageId = messageId,
        inlineMessageId = inlineMessageId,
    ),
)

/** Отвечает на нажатие кнопки (`answerCallbackQuery`). */
suspend fun WbChatClient.answerCallbackQuery(
    callbackQueryId: String,
    text: String? = null,
    showAlert: Boolean? = null,
    url: String? = null,
    cacheTime: Int? = null,
): Boolean = postJson(
    "answerCallbackQuery",
    AnswerCallbackQueryRequest(
        callbackQueryId = callbackQueryId,
        text = text,
        showAlert = showAlert,
        url = url,
        cacheTime = cacheTime,
    ),
)

/** Отвечает на inline-запрос списком результатов (`answerInlineQuery`). */
suspend fun WbChatClient.answerInlineQuery(
    inlineQueryId: String,
    results: List<InlineQueryResult>,
    nextOffset: String? = null,
    cacheTime: Int? = null,
    isPersonal: Boolean? = null,
    button: InlineQueryResultsButton? = null,
    switchPmText: String? = null,
    switchPmParameter: String? = null,
): Boolean = postJson(
    "answerInlineQuery",
    AnswerInlineQueryRequest(
        inlineQueryId = inlineQueryId,
        results = results,
        nextOffset = nextOffset,
        cacheTime = cacheTime,
        isPersonal = isPersonal,
        button = button,
        switchPmText = switchPmText,
        switchPmParameter = switchPmParameter,
    ),
)

/** Отвечает на запрос страницы бота (`answerWebAppQuery`). */
suspend fun WbChatClient.answerWebAppQuery(
    webAppQueryId: String,
    result: InlineQueryResult,
): WebAppAnswer = postJson(
    "answerWebAppQuery",
    AnswerWebAppQueryRequest(webAppQueryId = webAppQueryId, result = result),
)

/** Отвечает на вызов гостем (`answerGuestQuery`). */
suspend fun WbChatClient.answerGuestQuery(
    guestQueryId: String,
    result: InlineQueryResult,
): SentGuestMessage = postJson(
    "answerGuestQuery",
    AnswerGuestQueryRequest(guestQueryId = guestQueryId, result = result),
)

/** Проверяет данные запуска страницы и называет человека, который её открыл (`getLaunchUser`). */
suspend fun WbChatClient.getLaunchUser(launchData: String): WebAppInitData =
    postJson("getLaunchUser", GetLaunchUserRequest(launchData = launchData))
