package ru.blackrandcrf.wbchat.models

/**
 * Разметка текста сообщений и подписей.
 */
enum class ParseMode(val value: String) {
    MARKDOWN_V2("MarkdownV2"),
    MARKDOWN("Markdown"),
    HTML("HTML"),
}

/**
 * Действие бота в чате для `sendChatAction`.
 */
enum class ChatAction(val value: String) {
    TYPING("typing"),
    UPLOAD_PHOTO("upload_photo"),
    RECORD_VIDEO("record_video"),
    UPLOAD_VIDEO("upload_video"),
    RECORD_VOICE("record_voice"),
    UPLOAD_VOICE("upload_voice"),
    UPLOAD_DOCUMENT("upload_document"),
    CHOOSE_STICKER("choose_sticker"),
    FIND_LOCATION("find_location"),
    RECORD_VIDEO_NOTE("record_video_note"),
    UPLOAD_VIDEO_NOTE("upload_video_note"),
}

/**
 * Виды обновлений (`allowed_updates`).
 */
enum class UpdateType(val value: String) {
    MESSAGE("message"),
    EDITED_MESSAGE("edited_message"),
    CHANNEL_POST("channel_post"),
    EDITED_CHANNEL_POST("edited_channel_post"),
    CALLBACK_QUERY("callback_query"),
    MY_CHAT_MEMBER("my_chat_member"),
    MESSAGE_REACTION("message_reaction"),
    INLINE_QUERY("inline_query"),
    CHOSEN_INLINE_RESULT("chosen_inline_result"),
    CHAT_MEMBER("chat_member"),
    CHAT_JOIN_REQUEST("chat_join_request"),
    POLL("poll"),
    POLL_ANSWER("poll_answer"),
    STOPPED_MESSAGE_GENERATION("stopped_message_generation"),
    GUEST_MESSAGE("guest_message"),
    MANAGED_BOT("managed_bot"),
}

/**
 * Эмодзи игр для `sendDice`.
 */
enum class DiceEmoji(val value: String) {
    DICE("🎲"),
    DART("🎯"),
    BASKETBALL("🏀"),
    FOOTBALL("⚽"),
    BOWLING("🎳"),
    SLOT_MACHINE("🎰"),
    COIN("🪙"),
}

/**
 * Цвет кнопки `InlineKeyboardButton` и клавиатурной кнопки.
 */
enum class ButtonStyle(val value: String) {
    PRIMARY("primary"),
    SUCCESS("success"),
    DANGER("danger"),
}

/**
 * Формат стикера.
 */
enum class StickerFormat(val value: String) {
    STATIC("static"),
    ANIMATED("animated"),
    VIDEO("video"),
}

/**
 * Тип набора стикеров.
 */
enum class StickerType(val value: String) {
    REGULAR("regular"),
    CUSTOM_EMOJI("custom_emoji"),
}

/**
 * Тип опроса.
 */
enum class PollType(val value: String) {
    REGULAR("regular"),
    QUIZ("quiz"),
}

/**
 * Решение по заявке на вступление для `answerChatJoinRequestQuery`.
 */
enum class JoinRequestDecision(val value: String) {
    APPROVE("approve"),
    DECLINE("decline"),
    QUEUE("queue"),
}

/**
 * Режим обработки нажатий кнопок (`setMySettings`).
 */
enum class CallbackQueryMode(val value: String) {
    DEFAULT("default"),
    AUTO("auto"),
    INLINE("inline"),
}
