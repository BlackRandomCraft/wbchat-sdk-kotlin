package ru.blackrandcrf.wbchat.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonPrimitive

/**
 * Пустой объект: кнопка `callback_game` запускает игру сообщения.
 */
@Serializable
class CallbackGame {
    override fun equals(other: Any?): Boolean = other is CallbackGame
    override fun hashCode(): Int = javaClass.hashCode()
    override fun toString(): String = "CallbackGame()"
}

/**
 * Что копирует кнопка.
 */
@Serializable
data class CopyTextButton(
    val text: String,
)

/**
 * Вход на сайт бота.
 */
@Serializable
data class LoginUrl(
    val url: String,
    @SerialName("forward_text") val forwardText: String? = null,
    @SerialName("bot_username") val botUsername: String? = null,
    @SerialName("request_write_access") val requestWriteAccess: Boolean? = null,
)

/**
 * Страница бота.
 */
@Serializable
data class WebAppInfo(
    val url: String,
)

/**
 * Кнопка под сообщением: `text` и одно из полей действия.
 */
@Serializable
data class InlineKeyboardButton(
    val text: String,
    val url: String? = null,
    @SerialName("callback_data") val callbackData: String? = null,
    @SerialName("web_app") val webApp: WebAppInfo? = null,
    @SerialName("switch_inline_query") val switchInlineQuery: String? = null,
    @SerialName("switch_inline_query_current_chat") val switchInlineQueryCurrentChat: String? = null,
    @SerialName("switch_inline_query_chosen_chat") val switchInlineQueryChosenChat: JsonElement? = null,
    @SerialName("copy_text") val copyText: CopyTextButton? = null,
    @SerialName("callback_game") val callbackGame: CallbackGame? = null,
    @SerialName("login_url") val loginUrl: LoginUrl? = null,
    val disabled: Boolean? = null,
    val style: String? = null,
    @SerialName("icon_custom_emoji_id") val iconCustomEmojiId: String? = null,
)

/**
 * Кнопки под сообщением.
 */
@Serializable
data class InlineKeyboardMarkup(
    @SerialName("inline_keyboard") val inlineKeyboard: List<List<InlineKeyboardButton>>,
)

/**
 * Параметры запроса создания управляемого бота на клавиатуре.
 */
@Serializable
data class RequestManagedBot(
    @SerialName("request_id") val requestId: Int,
    @SerialName("suggested_name") val suggestedName: String? = null,
    @SerialName("suggested_username") val suggestedUsername: String? = null,
)

/**
 * Кнопка обычной клавиатуры.
 */
@Serializable
data class KeyboardButton(
    val text: String,
    @SerialName("request_contact") val requestContact: Boolean? = null,
    @SerialName("request_location") val requestLocation: Boolean? = null,
    @SerialName("web_app") val webApp: WebAppInfo? = null,
    @SerialName("request_managed_bot") val requestManagedBot: RequestManagedBot? = null,
    val style: String? = null,
    @SerialName("icon_custom_emoji_id") val iconCustomEmojiId: String? = null,
)

/**
 * Кнопки или клавиатура: один из видов (`inline_keyboard`, `keyboard`, `remove_keyboard`, `force_reply`).
 */
@Serializable
data class ReplyMarkup(
    @SerialName("inline_keyboard") val inlineKeyboard: List<List<InlineKeyboardButton>>? = null,
    val keyboard: List<List<KeyboardButton>>? = null,
    @SerialName("resize_keyboard") val resizeKeyboard: Boolean? = null,
    @SerialName("one_time_keyboard") val oneTimeKeyboard: Boolean? = null,
    @SerialName("is_persistent") val isPersistent: Boolean? = null,
    @SerialName("input_field_placeholder") val inputFieldPlaceholder: String? = null,
    val selective: Boolean? = null,
    @SerialName("remove_keyboard") val removeKeyboard: Boolean? = null,
    @SerialName("force_reply") val forceReply: Boolean? = null,
) {
    companion object {
        fun inline(rows: List<List<InlineKeyboardButton>>) = ReplyMarkup(inlineKeyboard = rows)

        fun keyboard(
            rows: List<List<KeyboardButton>>,
            resizeKeyboard: Boolean? = null,
            oneTimeKeyboard: Boolean? = null,
            isPersistent: Boolean? = null,
            inputFieldPlaceholder: String? = null,
            selective: Boolean? = null,
        ) = ReplyMarkup(
            keyboard = rows,
            resizeKeyboard = resizeKeyboard,
            oneTimeKeyboard = oneTimeKeyboard,
            isPersistent = isPersistent,
            inputFieldPlaceholder = inputFieldPlaceholder,
            selective = selective,
        )

        fun removeKeyboard(selective: Boolean? = null) =
            ReplyMarkup(removeKeyboard = true, selective = selective)

        fun forceReply(
            inputFieldPlaceholder: String? = null,
            selective: Boolean? = null,
        ) = ReplyMarkup(
            forceReply = true,
            inputFieldPlaceholder = inputFieldPlaceholder,
            selective = selective,
        )
    }
}

/**
 * Кнопка меню бота.
 */
@Serializable
data class MenuButton(
    val type: String,
    val text: String? = null,
    @SerialName("web_app") val webApp: WebAppInfo? = null,
) {
    companion object {
        fun default() = MenuButton(type = "default")
        fun commands() = MenuButton(type = "commands")
        fun webApp(text: String, url: String) = MenuButton(
            type = "web_app",
            text = text,
            webApp = WebAppInfo(url),
        )
    }
}

/**
 * Команда бота.
 */
@Serializable
data class BotCommand(
    val command: String,
    val description: String,
    @SerialName("is_ephemeral") val isEphemeral: Boolean? = null,
)

/**
 * Для кого команды: `default`, `all_private_chats`, `all_group_chats`, `all_chat_administrators`,
 * `chat`, `chat_administrators`, `chat_member`.
 */
@Serializable
data class BotCommandScope(
    val type: String,
    @SerialName("chat_id") val chatId: JsonPrimitive? = null,
    @SerialName("user_id") val userId: Long? = null,
) {
    companion object {
        fun default() = BotCommandScope(type = "default")
        fun allPrivateChats() = BotCommandScope(type = "all_private_chats")
        fun allGroupChats() = BotCommandScope(type = "all_group_chats")
        fun allChatAdministrators() = BotCommandScope(type = "all_chat_administrators")
        fun chat(chatId: Long) = BotCommandScope(type = "chat", chatId = JsonPrimitive(chatId))
        fun chat(username: String) = BotCommandScope(type = "chat", chatId = JsonPrimitive(username))
        fun chatAdministrators(chatId: Long) =
            BotCommandScope(type = "chat_administrators", chatId = JsonPrimitive(chatId))

        fun chatAdministrators(username: String) =
            BotCommandScope(type = "chat_administrators", chatId = JsonPrimitive(username))

        fun chatMember(chatId: Long, userId: Long) =
            BotCommandScope(type = "chat_member", chatId = JsonPrimitive(chatId), userId = userId)

        fun chatMember(username: String, userId: Long) =
            BotCommandScope(type = "chat_member", chatId = JsonPrimitive(username), userId = userId)
    }
}
