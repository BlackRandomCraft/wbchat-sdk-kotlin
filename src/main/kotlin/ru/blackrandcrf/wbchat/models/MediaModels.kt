package ru.blackrandcrf.wbchat.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Фото.
 */
@Serializable
data class PhotoSize(
    @SerialName("file_id") val fileId: String,
    @SerialName("file_unique_id") val fileUniqueId: String,
    @SerialName("file_size") val fileSize: Long,
    val width: Int,
    val height: Int,
)

/**
 * Видео.
 */
@Serializable
data class Video(
    @SerialName("file_id") val fileId: String,
    @SerialName("file_unique_id") val fileUniqueId: String,
    @SerialName("file_size") val fileSize: Long,
    val width: Int,
    val height: Int,
    val duration: Int,
    @SerialName("file_name") val fileName: String? = null,
    @SerialName("mime_type") val mimeType: String? = null,
)

/**
 * Анимация.
 */
@Serializable
data class Animation(
    @SerialName("file_id") val fileId: String,
    @SerialName("file_unique_id") val fileUniqueId: String,
    @SerialName("file_size") val fileSize: Long,
    val width: Int,
    val height: Int,
    val duration: Int,
    @SerialName("file_name") val fileName: String? = null,
    @SerialName("mime_type") val mimeType: String? = null,
)

/**
 * Файл (документ).
 */
@Serializable
data class Document(
    @SerialName("file_id") val fileId: String,
    @SerialName("file_unique_id") val fileUniqueId: String,
    @SerialName("file_size") val fileSize: Long,
    @SerialName("file_name") val fileName: String? = null,
    @SerialName("mime_type") val mimeType: String? = null,
)

/**
 * Музыка.
 */
@Serializable
data class Audio(
    @SerialName("file_id") val fileId: String,
    @SerialName("file_unique_id") val fileUniqueId: String,
    @SerialName("file_size") val fileSize: Long,
    val duration: Int,
    val title: String? = null,
    val performer: String? = null,
    @SerialName("file_name") val fileName: String? = null,
    @SerialName("mime_type") val mimeType: String? = null,
)

/**
 * Голосовое сообщение.
 */
@Serializable
data class Voice(
    @SerialName("file_id") val fileId: String,
    @SerialName("file_unique_id") val fileUniqueId: String,
    @SerialName("file_size") val fileSize: Long,
    val duration: Int,
    @SerialName("mime_type") val mimeType: String? = null,
)

/**
 * Круглое видео.
 */
@Serializable
data class VideoNote(
    @SerialName("file_id") val fileId: String,
    @SerialName("file_unique_id") val fileUniqueId: String,
    @SerialName("file_size") val fileSize: Long,
    val length: Int,
    val duration: Int,
)

/**
 * Стикер.
 */
@Serializable
data class Sticker(
    @SerialName("file_id") val fileId: String,
    @SerialName("file_unique_id") val fileUniqueId: String,
    @SerialName("file_size") val fileSize: Long,
    val type: String,
    val width: Int,
    val height: Int,
    val emoji: String,
    @SerialName("is_animated") val isAnimated: Boolean,
    @SerialName("is_video") val isVideo: Boolean,
    @SerialName("set_name") val setName: String? = null,
    @SerialName("custom_emoji_id") val customEmojiId: String? = null,
)

/**
 * Набор стикеров.
 */
@Serializable
data class StickerSet(
    val name: String,
    val title: String,
    @SerialName("sticker_type") val stickerType: String,
    val stickers: List<Sticker>,
    val thumbnail: Sticker? = null,
)

/**
 * Набор без стикеров.
 */
@Serializable
data class StickerSetInfo(
    val name: String,
    val title: String,
    @SerialName("sticker_type") val stickerType: String,
    @SerialName("sticker_count") val stickerCount: Int,
)

/**
 * Ответ `getOwnedStickerSets`.
 */
@Serializable
data class OwnedStickerSets(
    @SerialName("sticker_sets") val stickerSets: List<StickerSetInfo>,
)

/**
 * Файл, который можно скачать или положить в набор.
 */
@Serializable
data class File(
    @SerialName("file_id") val fileId: String,
    @SerialName("file_unique_id") val fileUniqueId: String,
    @SerialName("file_size") val fileSize: Long,
    @SerialName("file_path") val filePath: String? = null,
)

/**
 * Файл с подписью для альбома и `editMessageMedia`.
 */
@Serializable
data class InputMedia(
    val type: String,
    val media: String,
    val caption: String? = null,
    @SerialName("parse_mode") val parseMode: String? = null,
    @SerialName("caption_entities") val captionEntities: List<MessageEntity>? = null,
    @SerialName("has_spoiler") val hasSpoiler: Boolean? = null,
    val width: Int? = null,
    val height: Int? = null,
    val duration: Int? = null,
    val title: String? = null,
    val performer: String? = null,
)

/**
 * Стикер для набора.
 */
@Serializable
data class InputSticker(
    val sticker: String,
    val format: String,
    @SerialName("emoji_list") val emojiList: List<String>,
)

/**
 * Своя картинка бота (`type = "static"`).
 */
@Serializable
data class InputProfilePhoto(
    val type: String = "static",
    val photo: String,
)
