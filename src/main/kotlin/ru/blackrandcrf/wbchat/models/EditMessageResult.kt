package ru.blackrandcrf.wbchat.models

import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.buildClassSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.JsonEncoder
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.booleanOrNull

/**
 * Результат методов редактирования сообщений (`editMessageText`, `editMessageCaption`,
 * `editMessageMedia`, `editMessageReplyMarkup`, `setGameScore`):
 * либо обновлённое [Message], либо `true` для inline-сообщений.
 */
@Serializable(with = EditMessageResultSerializer::class)
sealed interface EditMessageResult {
    data class EditedMessage(val message: Message) : EditMessageResult
    data class InlineSuccess(val success: Boolean) : EditMessageResult
}

internal object EditMessageResultSerializer : KSerializer<EditMessageResult> {
    override val descriptor: SerialDescriptor = buildClassSerialDescriptor("EditMessageResult")

    override fun deserialize(decoder: Decoder): EditMessageResult {
        val jsonDecoder = decoder as? JsonDecoder
            ?: error("EditMessageResultSerializer supports JSON only")
        return when (val element = jsonDecoder.decodeJsonElement()) {
            is JsonPrimitive -> EditMessageResult.InlineSuccess(
                element.booleanOrNull ?: error("Expected boolean in EditMessageResult, got $element")
            )
            is JsonObject -> EditMessageResult.EditedMessage(
                jsonDecoder.json.decodeFromJsonElement(Message.serializer(), element)
            )
            else -> error("Unexpected JSON element for EditMessageResult: $element")
        }
    }

    override fun serialize(encoder: Encoder, value: EditMessageResult) {
        val jsonEncoder = encoder as? JsonEncoder
            ?: error("EditMessageResultSerializer supports JSON only")
        when (value) {
            is EditMessageResult.EditedMessage ->
                jsonEncoder.encodeJsonElement(jsonEncoder.json.encodeToJsonElement(Message.serializer(), value.message))
            is EditMessageResult.InlineSuccess ->
                jsonEncoder.encodeBoolean(value.success)
        }
    }
}
