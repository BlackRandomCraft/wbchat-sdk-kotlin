package ru.blackrandcrf.wbchat.models

/**
 * Маркер области видимости для DSL построения клавиатур.
 */
@DslMarker
annotation class KeyboardDsl

/**
 * Строит [ReplyMarkup] с inline-клавиатурой.
 */
fun inlineKeyboard(block: InlineKeyboardBuilder.() -> Unit): ReplyMarkup =
    ReplyMarkup.inline(InlineKeyboardBuilder().apply(block).build())

/**
 * Строит [InlineKeyboardMarkup] для методов редактирования сообщений и опросов
 * (`editMessageText`, `editMessageReplyMarkup`, `stopPoll` и др.).
 */
fun inlineKeyboardMarkup(block: InlineKeyboardBuilder.() -> Unit): InlineKeyboardMarkup =
    InlineKeyboardMarkup(inlineKeyboard = InlineKeyboardBuilder().apply(block).build())

/**
 * Строит [ReplyMarkup] с обычной клавиатурой.
 */
fun replyKeyboard(
    resizeKeyboard: Boolean? = null,
    oneTimeKeyboard: Boolean? = null,
    isPersistent: Boolean? = null,
    inputFieldPlaceholder: String? = null,
    selective: Boolean? = null,
    block: ReplyKeyboardBuilder.() -> Unit,
): ReplyMarkup = ReplyMarkup.keyboard(
    rows = ReplyKeyboardBuilder().apply(block).build(),
    resizeKeyboard = resizeKeyboard,
    oneTimeKeyboard = oneTimeKeyboard,
    isPersistent = isPersistent,
    inputFieldPlaceholder = inputFieldPlaceholder,
    selective = selective,
)

/**
 * Билдер рядов inline-клавиатуры.
 */
@KeyboardDsl
class InlineKeyboardBuilder {
    private val rows = mutableListOf<List<InlineKeyboardButton>>()

    /**
     * Добавляет ряд кнопок.
     */
    fun row(block: InlineRowBuilder.() -> Unit) {
        rows += InlineRowBuilder().apply(block).build()
    }

    internal fun build(): List<List<InlineKeyboardButton>> = rows.toList()
}

/**
 * Билдер кнопок в ряду inline-клавиатуры.
 */
@KeyboardDsl
class InlineRowBuilder {
    private val buttons = mutableListOf<InlineKeyboardButton>()

    /**
     * Кнопка с `callback_data`.
     */
    fun callback(
        text: String,
        data: String,
        style: ButtonStyle? = null,
        iconCustomEmojiId: String? = null,
        disabled: Boolean? = null,
    ) {
        buttons += InlineKeyboardButton(
            text = text,
            callbackData = data,
            disabled = disabled,
            style = style?.value,
            iconCustomEmojiId = iconCustomEmojiId,
        )
    }

    /**
     * Кнопка-ссылка.
     */
    fun url(
        text: String,
        url: String,
        style: ButtonStyle? = null,
        iconCustomEmojiId: String? = null,
        disabled: Boolean? = null,
    ) {
        buttons += InlineKeyboardButton(
            text = text,
            url = url,
            disabled = disabled,
            style = style?.value,
            iconCustomEmojiId = iconCustomEmojiId,
        )
    }

    /**
     * Кнопка открытия Web App (страницы бота).
     */
    fun webApp(
        text: String,
        url: String,
        style: ButtonStyle? = null,
        iconCustomEmojiId: String? = null,
        disabled: Boolean? = null,
    ) {
        buttons += InlineKeyboardButton(
            text = text,
            webApp = WebAppInfo(url = url),
            disabled = disabled,
            style = style?.value,
            iconCustomEmojiId = iconCustomEmojiId,
        )
    }

    /**
     * Кнопка копирования текста в буфер обмена.
     */
    fun copy(
        text: String,
        copyText: String,
        style: ButtonStyle? = null,
        iconCustomEmojiId: String? = null,
        disabled: Boolean? = null,
    ) {
        buttons += InlineKeyboardButton(
            text = text,
            copyText = CopyTextButton(text = copyText),
            disabled = disabled,
            style = style?.value,
            iconCustomEmojiId = iconCustomEmojiId,
        )
    }

    /**
     * Кнопка запуска inline-запроса в выбранном чате.
     */
    fun switchInline(
        text: String,
        query: String = "",
        style: ButtonStyle? = null,
        iconCustomEmojiId: String? = null,
        disabled: Boolean? = null,
    ) {
        buttons += InlineKeyboardButton(
            text = text,
            switchInlineQuery = query,
            disabled = disabled,
            style = style?.value,
            iconCustomEmojiId = iconCustomEmojiId,
        )
    }

    /**
     * Кнопка запуска inline-запроса в текущем чате.
     */
    fun switchInlineCurrentChat(
        text: String,
        query: String = "",
        style: ButtonStyle? = null,
        iconCustomEmojiId: String? = null,
        disabled: Boolean? = null,
    ) {
        buttons += InlineKeyboardButton(
            text = text,
            switchInlineQueryCurrentChat = query,
            disabled = disabled,
            style = style?.value,
            iconCustomEmojiId = iconCustomEmojiId,
        )
    }

    /**
     * Кнопка авторизации через [LoginUrl].
     */
    fun login(
        text: String,
        url: String,
        forwardText: String? = null,
        botUsername: String? = null,
        requestWriteAccess: Boolean? = null,
        style: ButtonStyle? = null,
        iconCustomEmojiId: String? = null,
        disabled: Boolean? = null,
    ) {
        buttons += InlineKeyboardButton(
            text = text,
            loginUrl = LoginUrl(
                url = url,
                forwardText = forwardText,
                botUsername = botUsername,
                requestWriteAccess = requestWriteAccess,
            ),
            disabled = disabled,
            style = style?.value,
            iconCustomEmojiId = iconCustomEmojiId,
        )
    }

    /**
     * Кнопка запуска игры (`callback_game`).
     */
    fun game(
        text: String,
        style: ButtonStyle? = null,
        iconCustomEmojiId: String? = null,
        disabled: Boolean? = null,
    ) {
        buttons += InlineKeyboardButton(
            text = text,
            callbackGame = CallbackGame(),
            disabled = disabled,
            style = style?.value,
            iconCustomEmojiId = iconCustomEmojiId,
        )
    }

    /**
     * Добавляет готовую кнопку [InlineKeyboardButton].
     */
    fun button(button: InlineKeyboardButton) {
        buttons += button
    }

    internal fun build(): List<InlineKeyboardButton> = buttons.toList()
}

/**
 * Билдер рядов обычной клавиатуры.
 */
@KeyboardDsl
class ReplyKeyboardBuilder {
    private val rows = mutableListOf<List<KeyboardButton>>()

    /**
     * Добавляет ряд кнопок.
     */
    fun row(block: ReplyRowBuilder.() -> Unit) {
        rows += ReplyRowBuilder().apply(block).build()
    }

    internal fun build(): List<List<KeyboardButton>> = rows.toList()
}

/**
 * Билдер кнопок в ряду обычной клавиатуры.
 */
@KeyboardDsl
class ReplyRowBuilder {
    private val buttons = mutableListOf<KeyboardButton>()

    /**
     * Обычная текстовая кнопка.
     */
    fun text(
        text: String,
        style: ButtonStyle? = null,
        iconCustomEmojiId: String? = null,
    ) {
        buttons += KeyboardButton(
            text = text,
            style = style?.value,
            iconCustomEmojiId = iconCustomEmojiId,
        )
    }

    /**
     * Кнопка запроса контакта пользователя.
     */
    fun contact(
        text: String,
        style: ButtonStyle? = null,
        iconCustomEmojiId: String? = null,
    ) {
        buttons += KeyboardButton(
            text = text,
            requestContact = true,
            style = style?.value,
            iconCustomEmojiId = iconCustomEmojiId,
        )
    }

    /**
     * Кнопка запроса геолокации пользователя.
     */
    fun location(
        text: String,
        style: ButtonStyle? = null,
        iconCustomEmojiId: String? = null,
    ) {
        buttons += KeyboardButton(
            text = text,
            requestLocation = true,
            style = style?.value,
            iconCustomEmojiId = iconCustomEmojiId,
        )
    }

    /**
     * Кнопка открытия Web App (страницы бота).
     */
    fun webApp(
        text: String,
        url: String,
        style: ButtonStyle? = null,
        iconCustomEmojiId: String? = null,
    ) {
        buttons += KeyboardButton(
            text = text,
            webApp = WebAppInfo(url = url),
            style = style?.value,
            iconCustomEmojiId = iconCustomEmojiId,
        )
    }

    /**
     * Кнопка запроса создания управляемого бота.
     */
    fun requestManagedBot(
        text: String,
        requestId: Int,
        suggestedName: String? = null,
        suggestedUsername: String? = null,
        style: ButtonStyle? = null,
        iconCustomEmojiId: String? = null,
    ) {
        buttons += KeyboardButton(
            text = text,
            requestManagedBot = RequestManagedBot(
                requestId = requestId,
                suggestedName = suggestedName,
                suggestedUsername = suggestedUsername,
            ),
            style = style?.value,
            iconCustomEmojiId = iconCustomEmojiId,
        )
    }

    /**
     * Добавляет готовую кнопку [KeyboardButton].
     */
    fun button(button: KeyboardButton) {
        buttons += button
    }

    internal fun build(): List<KeyboardButton> = buttons.toList()
}
