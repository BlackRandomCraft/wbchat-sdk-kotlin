# wbchat-sdk-kotlin

Неофициальный Kotlin SDK для HTTP API ботов **WB Chat** (`https://chat.wb.ru/v3/api`), построенный по официальной спецификации OpenAPI 3.1.0 на базе **Ktor Client**, **kotlinx.serialization** и **Kotlin Coroutines**.

## Возможности

- Полное покрытие методов OpenAPI спецификации:
  - **Сообщения**: `sendMessage`, `sendMessageDraft`, `sendChatAction`, `forwardMessage`/`forwardMessages`, `copyMessage`/`copyMessages`, `sendPoll`, `stopPoll`, `setMessageReaction`, `editMessageText`, `editMessageCaption`, `deleteMessage`/`deleteMessages`, `sendLocation`, `editMessageLiveLocation`, `stopMessageLiveLocation`, `sendDice`, `sendGame`, `setGameScore`, `getGameHighScores`, `sendChecklist`, `editMessageChecklist`, `sendContact`, `sendVenue`, эфемерные сообщения (`editEphemeralMessageText`, `editEphemeralMessageReplyMarkup`, `deleteEphemeralMessage`).
  - **Файлы**: `sendPhoto`, `sendDocument`, `sendVideo`, `sendAnimation`, `sendAudio`, `sendVoice`, `sendVideoNote`, `sendMediaGroup`, `editMessageMedia`, `getFile`, `downloadFile`.
  - **Кнопки, Inline и Страницы**: `editMessageReplyMarkup`, `answerCallbackQuery`, `answerInlineQuery`, `answerWebAppQuery`, `answerGuestQuery`, `getLaunchUser`.
  - **Участники, чат и модерация**: `getChat`, `getChatMember`, `getChatAdministrators`, `getChatMemberCount`, `banChatMember`, `unbanChatMember`, `restrictChatMember`, `setChatPermissions`, `promoteChatMember`, `setChatMemberTag`, `setChatAdministratorCustomTitle`, `pinChatMessage`, `unpinChatMessage`, `unpinAllChatMessages`, `approveChatJoinRequest`, `declineChatJoinRequest`, `answerChatJoinRequestQuery`, `sendChatJoinRequestWebApp`, ссылки-приглашения и темы форума.
  - **Профиль и настройки бота**: `getMe`, команды, кнопка меню, `setMySettings`, `setMyWebApp`, `setMyGame`, имя/описание/фото профиля, права администратора по умолчанию, звонки (`getCallsAccess`, `setMyCalls`), управляемые боты.
  - **Стикеры**: `sendSticker`, `uploadStickerFile`, `createNewStickerSet`, `addStickerToSet`, `replaceStickerInSet`, `deleteStickerFromSet`, `setStickerPositionInSet`, `setStickerEmojiList`, `setStickerSetThumbnail`, `setStickerSetTitle`, `deleteStickerSet`, `getStickerSet`, `getCustomEmojiStickers`, `getOwnedStickerSets`.
  - **Вебхук и обновления**: `getUpdates`, `setWebhook`, `deleteWebhook`, `getWebhookInfo`, `closeConnection`, `logOut`, а также `updatesFlow` (long polling) и `parseWebhookUpdate`.

## Быстрый старт

```kotlin
import kotlinx.coroutines.runBlocking
import ru.wb.chat.sdk.*
import ru.wb.chat.sdk.models.*

fun main() = runBlocking {
    val client = WbChatClient(token = System.getenv("WB_BOT_TOKEN"))

    client.use { bot ->
        val me = bot.getMe()
        println("Запущен бот: ${me.firstName} (@${me.username})")

        bot.updatesFlow().collect { update ->
            val msg = update.message ?: return@collect
            if (msg.text == "/start") {
                bot.sendMessage(
                    chatId = msg.chat.id,
                    text = "Привет! Я бот на <b>wbchat-sdk-kotlin</b>.",
                    parseMode = ParseMode.HTML,
                    replyMarkup = ReplyMarkup.inline(
                        listOf(
                            listOf(
                                InlineKeyboardButton(text = "Нажми меня", callbackData = "ping")
                            )
                        )
                    ),
                )
            }
        }
    }
}
```

## Отправка файлов

```kotlin
import java.io.File
import ru.wb.chat.sdk.models.InputFile

// По локальному файлу (multipart/form-data)
client.sendPhoto(
    chatId = chatId,
    photo = InputFile.fromFile(File("image.png"), contentType = "image/png"),
    caption = "Картинка",
)

// По file_id или URL
client.sendDocument(
    chatId = chatId,
    document = InputFile.fromFileId("..."),
)
```

## Обработка ошибок

Ошибки API (`ok = false`) выбрасываются как `WbChatApiException` с полями `errorCode`, `description`, `retryAfter` (для 429). В `WbChatConfig(maxRetriesOn429 = ...)` можно включить автоматический повтор при rate limit.
