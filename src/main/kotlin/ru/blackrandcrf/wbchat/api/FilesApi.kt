package ru.blackrandcrf.wbchat

import io.ktor.client.request.forms.FormBuilder
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import ru.blackrandcrf.wbchat.models.EditMessageResult
import ru.blackrandcrf.wbchat.models.File
import ru.blackrandcrf.wbchat.models.InlineKeyboardMarkup
import ru.blackrandcrf.wbchat.models.InputFile
import ru.blackrandcrf.wbchat.models.InputMedia
import ru.blackrandcrf.wbchat.models.Message
import ru.blackrandcrf.wbchat.models.MessageEntity
import ru.blackrandcrf.wbchat.models.ParseMode
import ru.blackrandcrf.wbchat.models.ReplyMarkup
import ru.blackrandcrf.wbchat.models.ReplyParameters

@Serializable
private data class GetFileRequest(
    @SerialName("file_id") val fileId: String,
)

@Serializable
private data class SendMediaGroupRequest(
    @SerialName("chat_id") val chatId: Long,
    val media: List<InputMedia>,
    @SerialName("message_thread_id") val messageThreadId: Long? = null,
    @SerialName("reply_parameters") val replyParameters: ReplyParameters? = null,
    @SerialName("reply_to_message_id") val replyToMessageId: Long? = null,
    @SerialName("protect_content") val protectContent: Boolean? = null,
    @SerialName("disable_notification") val disableNotification: Boolean? = null,
)

@Serializable
private data class EditMessageMediaRequest(
    val media: InputMedia,
    @SerialName("reply_markup") val replyMarkup: InlineKeyboardMarkup? = null,
    @SerialName("chat_id") val chatId: Long? = null,
    @SerialName("message_id") val messageId: Long? = null,
    @SerialName("inline_message_id") val inlineMessageId: String? = null,
)

private fun FormBuilder.appendCommonSendParams(
    chatId: Long,
    messageThreadId: Long?,
    replyParameters: ReplyParameters?,
    replyToMessageId: Long?,
    replyMarkup: ReplyMarkup?,
    protectContent: Boolean?,
    disableNotification: Boolean?,
    json: kotlinx.serialization.json.Json,
) {
    append("chat_id", chatId.toString())
    messageThreadId?.let { append("message_thread_id", it.toString()) }
    replyParameters?.let { append("reply_parameters", json.encodeToString(it)) }
    replyToMessageId?.let { append("reply_to_message_id", it.toString()) }
    replyMarkup?.let { append("reply_markup", json.encodeToString(it)) }
    protectContent?.let { append("protect_content", it.toString()) }
    disableNotification?.let { append("disable_notification", it.toString()) }
}

private fun FormBuilder.appendCaptionParams(
    caption: String?,
    parseMode: ParseMode?,
    captionEntities: List<MessageEntity>?,
    json: kotlinx.serialization.json.Json,
) {
    caption?.let { append("caption", it) }
    parseMode?.let { append("parse_mode", it.value) }
    captionEntities?.let { append("caption_entities", json.encodeToString(it)) }
}

/** Отправляет фото (`sendPhoto`). */
suspend fun WbChatClient.sendPhoto(
    chatId: Long,
    photo: InputFile,
    hasSpoiler: Boolean? = null,
    caption: String? = null,
    parseMode: ParseMode? = null,
    captionEntities: List<MessageEntity>? = null,
    messageThreadId: Long? = null,
    replyParameters: ReplyParameters? = null,
    replyToMessageId: Long? = null,
    replyMarkup: ReplyMarkup? = null,
    protectContent: Boolean? = null,
    disableNotification: Boolean? = null,
): Message = postMultipart("sendPhoto") {
    appendInputFile("photo", photo)
    hasSpoiler?.let { append("has_spoiler", it.toString()) }
    appendCaptionParams(caption, parseMode, captionEntities, json)
    appendCommonSendParams(
        chatId, messageThreadId, replyParameters, replyToMessageId,
        replyMarkup, protectContent, disableNotification, json,
    )
}

/** Отправляет файл как документ (`sendDocument`). */
suspend fun WbChatClient.sendDocument(
    chatId: Long,
    document: InputFile,
    caption: String? = null,
    parseMode: ParseMode? = null,
    captionEntities: List<MessageEntity>? = null,
    messageThreadId: Long? = null,
    replyParameters: ReplyParameters? = null,
    replyToMessageId: Long? = null,
    replyMarkup: ReplyMarkup? = null,
    protectContent: Boolean? = null,
    disableNotification: Boolean? = null,
): Message = postMultipart("sendDocument") {
    appendInputFile("document", document)
    appendCaptionParams(caption, parseMode, captionEntities, json)
    appendCommonSendParams(
        chatId, messageThreadId, replyParameters, replyToMessageId,
        replyMarkup, protectContent, disableNotification, json,
    )
}

/** Отправляет видео (`sendVideo`). */
suspend fun WbChatClient.sendVideo(
    chatId: Long,
    video: InputFile,
    hasSpoiler: Boolean? = null,
    width: Int? = null,
    height: Int? = null,
    duration: Int? = null,
    caption: String? = null,
    parseMode: ParseMode? = null,
    captionEntities: List<MessageEntity>? = null,
    messageThreadId: Long? = null,
    replyParameters: ReplyParameters? = null,
    replyToMessageId: Long? = null,
    replyMarkup: ReplyMarkup? = null,
    protectContent: Boolean? = null,
    disableNotification: Boolean? = null,
): Message = postMultipart("sendVideo") {
    appendInputFile("video", video)
    hasSpoiler?.let { append("has_spoiler", it.toString()) }
    width?.let { append("width", it.toString()) }
    height?.let { append("height", it.toString()) }
    duration?.let { append("duration", it.toString()) }
    appendCaptionParams(caption, parseMode, captionEntities, json)
    appendCommonSendParams(
        chatId, messageThreadId, replyParameters, replyToMessageId,
        replyMarkup, protectContent, disableNotification, json,
    )
}

/** Отправляет анимацию (`sendAnimation`). */
suspend fun WbChatClient.sendAnimation(
    chatId: Long,
    animation: InputFile,
    hasSpoiler: Boolean? = null,
    width: Int? = null,
    height: Int? = null,
    duration: Int? = null,
    caption: String? = null,
    parseMode: ParseMode? = null,
    captionEntities: List<MessageEntity>? = null,
    messageThreadId: Long? = null,
    replyParameters: ReplyParameters? = null,
    replyToMessageId: Long? = null,
    replyMarkup: ReplyMarkup? = null,
    protectContent: Boolean? = null,
    disableNotification: Boolean? = null,
): Message = postMultipart("sendAnimation") {
    appendInputFile("animation", animation)
    hasSpoiler?.let { append("has_spoiler", it.toString()) }
    width?.let { append("width", it.toString()) }
    height?.let { append("height", it.toString()) }
    duration?.let { append("duration", it.toString()) }
    appendCaptionParams(caption, parseMode, captionEntities, json)
    appendCommonSendParams(
        chatId, messageThreadId, replyParameters, replyToMessageId,
        replyMarkup, protectContent, disableNotification, json,
    )
}

/** Отправляет музыку (`sendAudio`). */
suspend fun WbChatClient.sendAudio(
    chatId: Long,
    audio: InputFile,
    duration: Int? = null,
    title: String? = null,
    performer: String? = null,
    caption: String? = null,
    parseMode: ParseMode? = null,
    captionEntities: List<MessageEntity>? = null,
    messageThreadId: Long? = null,
    replyParameters: ReplyParameters? = null,
    replyToMessageId: Long? = null,
    replyMarkup: ReplyMarkup? = null,
    protectContent: Boolean? = null,
    disableNotification: Boolean? = null,
): Message = postMultipart("sendAudio") {
    appendInputFile("audio", audio)
    duration?.let { append("duration", it.toString()) }
    title?.let { append("title", it) }
    performer?.let { append("performer", it) }
    appendCaptionParams(caption, parseMode, captionEntities, json)
    appendCommonSendParams(
        chatId, messageThreadId, replyParameters, replyToMessageId,
        replyMarkup, protectContent, disableNotification, json,
    )
}

/** Отправляет голосовое сообщение (`sendVoice`). */
suspend fun WbChatClient.sendVoice(
    chatId: Long,
    voice: InputFile,
    duration: Int? = null,
    caption: String? = null,
    parseMode: ParseMode? = null,
    captionEntities: List<MessageEntity>? = null,
    messageThreadId: Long? = null,
    replyParameters: ReplyParameters? = null,
    replyToMessageId: Long? = null,
    replyMarkup: ReplyMarkup? = null,
    protectContent: Boolean? = null,
    disableNotification: Boolean? = null,
): Message = postMultipart("sendVoice") {
    appendInputFile("voice", voice)
    duration?.let { append("duration", it.toString()) }
    appendCaptionParams(caption, parseMode, captionEntities, json)
    appendCommonSendParams(
        chatId, messageThreadId, replyParameters, replyToMessageId,
        replyMarkup, protectContent, disableNotification, json,
    )
}

/** Отправляет круглое видео (`sendVideoNote`). */
suspend fun WbChatClient.sendVideoNote(
    chatId: Long,
    videoNote: InputFile,
    length: Int? = null,
    duration: Int? = null,
    messageThreadId: Long? = null,
    replyParameters: ReplyParameters? = null,
    replyToMessageId: Long? = null,
    replyMarkup: ReplyMarkup? = null,
    protectContent: Boolean? = null,
    disableNotification: Boolean? = null,
): Message = postMultipart("sendVideoNote") {
    appendInputFile("video_note", videoNote)
    length?.let { append("length", it.toString()) }
    duration?.let { append("duration", it.toString()) }
    appendCommonSendParams(
        chatId, messageThreadId, replyParameters, replyToMessageId,
        replyMarkup, protectContent, disableNotification, json,
    )
}

/**
 * Отправляет альбом (`sendMediaGroup`).
 * Если элементы [media] используют `attach://<partName>`, передайте файлы в [attachments].
 */
suspend fun WbChatClient.sendMediaGroup(
    chatId: Long,
    media: List<InputMedia>,
    attachments: Map<String, InputFile> = emptyMap(),
    messageThreadId: Long? = null,
    replyParameters: ReplyParameters? = null,
    replyToMessageId: Long? = null,
    protectContent: Boolean? = null,
    disableNotification: Boolean? = null,
): List<Message> {
    if (attachments.isEmpty()) {
        return postJson(
            "sendMediaGroup",
            SendMediaGroupRequest(
                chatId = chatId,
                media = media,
                messageThreadId = messageThreadId,
                replyParameters = replyParameters,
                replyToMessageId = replyToMessageId,
                protectContent = protectContent,
                disableNotification = disableNotification,
            ),
        )
    }
    return postMultipart("sendMediaGroup") {
        append("chat_id", chatId.toString())
        append("media", json.encodeToString(media))
        messageThreadId?.let { append("message_thread_id", it.toString()) }
        replyParameters?.let { append("reply_parameters", json.encodeToString(it)) }
        replyToMessageId?.let { append("reply_to_message_id", it.toString()) }
        protectContent?.let { append("protect_content", it.toString()) }
        disableNotification?.let { append("disable_notification", it.toString()) }
        for ((partName, file) in attachments) {
            appendInputFile(partName, file)
        }
    }
}

/**
 * Заменяет файл в сообщении (`editMessageMedia`).
 * Если `media.media` использует `attach://<partName>`, передайте пару `(partName to file)` в [attachment].
 */
suspend fun WbChatClient.editMessageMedia(
    media: InputMedia,
    attachment: Pair<String, InputFile>? = null,
    replyMarkup: InlineKeyboardMarkup? = null,
    chatId: Long? = null,
    messageId: Long? = null,
    inlineMessageId: String? = null,
): EditMessageResult {
    if (attachment == null) {
        return postJson(
            "editMessageMedia",
            EditMessageMediaRequest(
                media = media,
                replyMarkup = replyMarkup,
                chatId = chatId,
                messageId = messageId,
                inlineMessageId = inlineMessageId,
            ),
        )
    }
    return postMultipart("editMessageMedia") {
        append("media", json.encodeToString(media))
        replyMarkup?.let { append("reply_markup", json.encodeToString(it)) }
        chatId?.let { append("chat_id", it.toString()) }
        messageId?.let { append("message_id", it.toString()) }
        inlineMessageId?.let { append("inline_message_id", it) }
        appendInputFile(attachment.first, attachment.second)
    }
}

/** Называет путь файла для скачивания (`getFile`). */
suspend fun WbChatClient.getFile(fileId: String): File =
    postJson("getFile", GetFileRequest(fileId = fileId))

/** Скачивает байты файла по `file_path` из `getFile` (`GET /file/bot<token>/<file_path>`). */
suspend fun WbChatClient.downloadFile(filePath: String): ByteArray =
    getFileBytes(filePath)
