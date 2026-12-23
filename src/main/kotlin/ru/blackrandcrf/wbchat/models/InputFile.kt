package ru.blackrandcrf.wbchat.models

import java.io.File

/**
 * Файл для отправки в методах WB Chat API.
 * Может быть передан как `file_id`, внешний `http(s)` URL, локальный [File] или массив байтов.
 */
sealed interface InputFile {
    /** Идентификатор файла, уже загруженного на серверы сервиса (`file_id`). */
    data class FileId(val fileId: String) : InputFile

    /** Внешний `http(s)` адрес, который шлюз скачает самостоятельно. */
    data class Url(val url: String) : InputFile

    /** Сырые байты файла для загрузки через `multipart/form-data`. */
    data class Bytes(
        val bytes: ByteArray,
        val fileName: String,
        val contentType: String = "application/octet-stream",
    ) : InputFile {
        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other !is Bytes) return false
            return bytes.contentEquals(other.bytes) &&
                fileName == other.fileName &&
                contentType == other.contentType
        }

        override fun hashCode(): Int {
            var result = bytes.contentHashCode()
            result = 31 * result + fileName.hashCode()
            result = 31 * result + contentType.hashCode()
            return result
        }
    }

    /** Локальный файл для загрузки через `multipart/form-data`. */
    data class LocalFile(
        val file: File,
        val contentType: String = "application/octet-stream",
    ) : InputFile

    companion object {
        fun fromFileId(fileId: String): InputFile = FileId(fileId)
        fun fromUrl(url: String): InputFile = Url(url)
        fun fromBytes(
            bytes: ByteArray,
            fileName: String,
            contentType: String = "application/octet-stream",
        ): InputFile = Bytes(bytes, fileName, contentType)

        fun fromFile(
            file: File,
            contentType: String = "application/octet-stream",
        ): InputFile = LocalFile(file, contentType)
    }
}
