package ru.blackrandcrf.wbchat

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import ru.blackrandcrf.wbchat.models.File
import ru.blackrandcrf.wbchat.models.InputFile
import ru.blackrandcrf.wbchat.models.InputSticker
import ru.blackrandcrf.wbchat.models.Message
import ru.blackrandcrf.wbchat.models.OwnedStickerSets
import ru.blackrandcrf.wbchat.models.ReplyMarkup
import ru.blackrandcrf.wbchat.models.ReplyParameters
import ru.blackrandcrf.wbchat.models.Sticker
import ru.blackrandcrf.wbchat.models.StickerFormat
import ru.blackrandcrf.wbchat.models.StickerSet
import ru.blackrandcrf.wbchat.models.StickerType

@Serializable
private data class SendStickerRequest(
    val sticker: String,
    @SerialName("chat_id") val chatId: Long,
    @SerialName("message_thread_id") val messageThreadId: Long? = null,
    @SerialName("reply_parameters") val replyParameters: ReplyParameters? = null,
    @SerialName("reply_to_message_id") val replyToMessageId: Long? = null,
    @SerialName("reply_markup") val replyMarkup: ReplyMarkup? = null,
    @SerialName("protect_content") val protectContent: Boolean? = null,
    @SerialName("disable_notification") val disableNotification: Boolean? = null,
)

@Serializable
private data class CreateNewStickerSetRequest(
    @SerialName("user_id") val userId: Long,
    val name: String,
    val title: String,
    @SerialName("sticker_type") val stickerType: String? = null,
    val stickers: List<InputSticker>,
    @SerialName("request_key") val requestKey: String? = null,
    @SerialName("launch_data") val launchData: String? = null,
)

@Serializable
private data class AddStickerToSetRequest(
    @SerialName("user_id") val userId: Long,
    val name: String,
    val sticker: InputSticker,
    @SerialName("request_key") val requestKey: String? = null,
    @SerialName("launch_data") val launchData: String? = null,
)

@Serializable
private data class ReplaceStickerInSetRequest(
    @SerialName("user_id") val userId: Long,
    val name: String,
    @SerialName("old_sticker") val oldSticker: String,
    val sticker: InputSticker,
    @SerialName("request_key") val requestKey: String? = null,
    @SerialName("launch_data") val launchData: String? = null,
)

@Serializable
private data class DeleteStickerFromSetRequest(
    val sticker: String,
    @SerialName("request_key") val requestKey: String? = null,
    @SerialName("launch_data") val launchData: String? = null,
)

@Serializable
private data class SetStickerPositionInSetRequest(
    val sticker: String,
    val position: Int,
    @SerialName("request_key") val requestKey: String? = null,
    @SerialName("launch_data") val launchData: String? = null,
)

@Serializable
private data class SetStickerEmojiListRequest(
    val sticker: String,
    @SerialName("emoji_list") val emojiList: List<String>,
    @SerialName("request_key") val requestKey: String? = null,
    @SerialName("launch_data") val launchData: String? = null,
)

@Serializable
private data class SetStickerSetThumbnailRequest(
    @SerialName("user_id") val userId: Long,
    val name: String,
    val thumbnail: String? = null,
    val format: String? = null,
    @SerialName("request_key") val requestKey: String? = null,
    @SerialName("launch_data") val launchData: String? = null,
)

@Serializable
private data class SetStickerSetTitleRequest(
    val name: String,
    val title: String,
    @SerialName("request_key") val requestKey: String? = null,
    @SerialName("launch_data") val launchData: String? = null,
)

@Serializable
private data class DeleteStickerSetRequest(
    val name: String,
    @SerialName("request_key") val requestKey: String? = null,
    @SerialName("launch_data") val launchData: String? = null,
)

@Serializable
private data class GetStickerSetRequest(
    val name: String,
)

@Serializable
private data class GetCustomEmojiStickersRequest(
    @SerialName("custom_emoji_ids") val customEmojiIds: List<String>,
)

@Serializable
private data class GetOwnedStickerSetsRequest(
    @SerialName("user_id") val userId: Long,
    @SerialName("request_key") val requestKey: String? = null,
    @SerialName("launch_data") val launchData: String? = null,
)

/** Отправляет стикер по его `file_id` (`sendSticker`). */
suspend fun WbChatClient.sendSticker(
    chatId: Long,
    stickerFileId: String,
    messageThreadId: Long? = null,
    replyParameters: ReplyParameters? = null,
    replyToMessageId: Long? = null,
    replyMarkup: ReplyMarkup? = null,
    protectContent: Boolean? = null,
    disableNotification: Boolean? = null,
): Message = postJson(
    "sendSticker",
    SendStickerRequest(
        sticker = stickerFileId,
        chatId = chatId,
        messageThreadId = messageThreadId,
        replyParameters = replyParameters,
        replyToMessageId = replyToMessageId,
        replyMarkup = replyMarkup,
        protectContent = protectContent,
        disableNotification = disableNotification,
    ),
)

/** Загружает файл стикера (`uploadStickerFile`). */
suspend fun WbChatClient.uploadStickerFile(
    userId: Long,
    stickerFormat: StickerFormat,
    sticker: InputFile,
): File = postMultipart("uploadStickerFile") {
    append("user_id", userId.toString())
    append("sticker_format", stickerFormat.value)
    appendInputFile("sticker", sticker)
}

/** Создаёт набор стикеров (`createNewStickerSet`). */
suspend fun WbChatClient.createNewStickerSet(
    userId: Long,
    name: String,
    title: String,
    stickers: List<InputSticker>,
    stickerType: StickerType? = null,
    attachments: Map<String, InputFile> = emptyMap(),
    requestKey: String? = null,
    launchData: String? = null,
): Boolean {
    if (attachments.isEmpty()) {
        return postJson(
            "createNewStickerSet",
            CreateNewStickerSetRequest(
                userId = userId,
                name = name,
                title = title,
                stickerType = stickerType?.value,
                stickers = stickers,
                requestKey = requestKey,
                launchData = launchData,
            ),
        )
    }
    return postMultipart("createNewStickerSet") {
        append("user_id", userId.toString())
        append("name", name)
        append("title", title)
        stickerType?.let { append("sticker_type", it.value) }
        append("stickers", json.encodeToString(stickers))
        requestKey?.let { append("request_key", it) }
        launchData?.let { append("launch_data", it) }
        for ((partName, file) in attachments) {
            appendInputFile(partName, file)
        }
    }
}

/** Добавляет стикер в набор (`addStickerToSet`). */
suspend fun WbChatClient.addStickerToSet(
    userId: Long,
    name: String,
    sticker: InputSticker,
    attachment: Pair<String, InputFile>? = null,
    requestKey: String? = null,
    launchData: String? = null,
): Boolean {
    if (attachment == null) {
        return postJson(
            "addStickerToSet",
            AddStickerToSetRequest(
                userId = userId,
                name = name,
                sticker = sticker,
                requestKey = requestKey,
                launchData = launchData,
            ),
        )
    }
    return postMultipart("addStickerToSet") {
        append("user_id", userId.toString())
        append("name", name)
        append("sticker", json.encodeToString(sticker))
        requestKey?.let { append("request_key", it) }
        launchData?.let { append("launch_data", it) }
        appendInputFile(attachment.first, attachment.second)
    }
}

/** Заменяет стикер набора другим (`replaceStickerInSet`). */
suspend fun WbChatClient.replaceStickerInSet(
    userId: Long,
    name: String,
    oldSticker: String,
    sticker: InputSticker,
    attachment: Pair<String, InputFile>? = null,
    requestKey: String? = null,
    launchData: String? = null,
): Boolean {
    if (attachment == null) {
        return postJson(
            "replaceStickerInSet",
            ReplaceStickerInSetRequest(
                userId = userId,
                name = name,
                oldSticker = oldSticker,
                sticker = sticker,
                requestKey = requestKey,
                launchData = launchData,
            ),
        )
    }
    return postMultipart("replaceStickerInSet") {
        append("user_id", userId.toString())
        append("name", name)
        append("old_sticker", oldSticker)
        append("sticker", json.encodeToString(sticker))
        requestKey?.let { append("request_key", it) }
        launchData?.let { append("launch_data", it) }
        appendInputFile(attachment.first, attachment.second)
    }
}

/** Убирает стикер из набора (`deleteStickerFromSet`). */
suspend fun WbChatClient.deleteStickerFromSet(
    sticker: String,
    requestKey: String? = null,
    launchData: String? = null,
): Boolean = postJson(
    "deleteStickerFromSet",
    DeleteStickerFromSetRequest(sticker = sticker, requestKey = requestKey, launchData = launchData),
)

/** Переставляет стикер в наборе (`setStickerPositionInSet`). */
suspend fun WbChatClient.setStickerPositionInSet(
    sticker: String,
    position: Int,
    requestKey: String? = null,
    launchData: String? = null,
): Boolean = postJson(
    "setStickerPositionInSet",
    SetStickerPositionInSetRequest(
        sticker = sticker,
        position = position,
        requestKey = requestKey,
        launchData = launchData,
    ),
)

/** Меняет эмодзи стикера (`setStickerEmojiList`). */
suspend fun WbChatClient.setStickerEmojiList(
    sticker: String,
    emojiList: List<String>,
    requestKey: String? = null,
    launchData: String? = null,
): Boolean = postJson(
    "setStickerEmojiList",
    SetStickerEmojiListRequest(
        sticker = sticker,
        emojiList = emojiList,
        requestKey = requestKey,
        launchData = launchData,
    ),
)

/** Задаёт обложку набора или снимает её (`setStickerSetThumbnail`). */
suspend fun WbChatClient.setStickerSetThumbnail(
    userId: Long,
    name: String,
    thumbnail: InputFile? = null,
    format: StickerFormat? = null,
    requestKey: String? = null,
    launchData: String? = null,
): Boolean {
    if (thumbnail != null && thumbnail.isUpload()) {
        return postMultipart("setStickerSetThumbnail") {
            append("user_id", userId.toString())
            append("name", name)
            appendInputFile("thumbnail", thumbnail)
            format?.let { append("format", it.value) }
            requestKey?.let { append("request_key", it) }
            launchData?.let { append("launch_data", it) }
        }
    }
    val thumbStr = when (thumbnail) {
        is InputFile.FileId -> thumbnail.fileId
        is InputFile.Url -> thumbnail.url
        else -> null
    }
    return postJson(
        "setStickerSetThumbnail",
        SetStickerSetThumbnailRequest(
            userId = userId,
            name = name,
            thumbnail = thumbStr,
            format = format?.value,
            requestKey = requestKey,
            launchData = launchData,
        ),
    )
}

/** Меняет название набора (`setStickerSetTitle`). */
suspend fun WbChatClient.setStickerSetTitle(
    name: String,
    title: String,
    requestKey: String? = null,
    launchData: String? = null,
): Boolean = postJson(
    "setStickerSetTitle",
    SetStickerSetTitleRequest(name = name, title = title, requestKey = requestKey, launchData = launchData),
)

/** Удаляет набор (`deleteStickerSet`). */
suspend fun WbChatClient.deleteStickerSet(
    name: String,
    requestKey: String? = null,
    launchData: String? = null,
): Boolean = postJson(
    "deleteStickerSet",
    DeleteStickerSetRequest(name = name, requestKey = requestKey, launchData = launchData),
)

/** Набор стикеров по имени (`getStickerSet`). */
suspend fun WbChatClient.getStickerSet(name: String): StickerSet =
    postJson("getStickerSet", GetStickerSetRequest(name = name))

/** Стикеры эмодзи по их `custom_emoji_id` (`getCustomEmojiStickers`). */
suspend fun WbChatClient.getCustomEmojiStickers(customEmojiIds: List<String>): List<Sticker> =
    postJson("getCustomEmojiStickers", GetCustomEmojiStickersRequest(customEmojiIds = customEmojiIds))

/** Наборы человека, которыми управляет бот (`getOwnedStickerSets`). */
suspend fun WbChatClient.getOwnedStickerSets(
    userId: Long,
    requestKey: String? = null,
    launchData: String? = null,
): OwnedStickerSets = postJson(
    "getOwnedStickerSets",
    GetOwnedStickerSetsRequest(userId = userId, requestKey = requestKey, launchData = launchData),
)
