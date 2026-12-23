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

## Подключение

Библиотека собрана под **JVM 17+**. Зависимости Ktor Client, Coroutines и `kotlinx.serialization` объявлены как `api` и подтягиваются автоматически.

### Вариант 1: Через Maven-репозиторий (Reposilite, рекомендуемый)

Добавьте репозиторий в `settings.gradle.kts` (или в `repositories` вашего `build.gradle.kts`):

```kotlin
dependencyResolutionManagement {
    repositories {
        mavenCentral()
        maven("https://repo.blackrandcrf.ru/releases")
    }
}
```

> Для `-SNAPSHOT` сборок подключите репозиторий `maven("https://repo.blackrandcrf.ru/snapshots")` и укажите версию с суффиксом `-SNAPSHOT`, например `0.1.0-SNAPSHOT`.

Подключите SDK в `build.gradle.kts`:

```kotlin
dependencies {
    // Релиз
    implementation("ru.blackrandcrf.wb.chat:wbchat-sdk-kotlin:0.1.0")
    // Или актуальный снапшот из ветки main
    // implementation("ru.blackrandcrf.wb.chat:wbchat-sdk-kotlin:0.1.0-SNAPSHOT")
}
```

### Вариант 2: Через JitPack (Gradle Kotlin DSL)

Добавьте репозиторий JitPack в `settings.gradle.kts` (или в `repositories` вашего `build.gradle.kts`):

```kotlin
dependencyResolutionManagement {
    repositories {
        mavenCentral()
        maven("https://jitpack.io")
    }
}
```

Подключите SDK в `build.gradle.kts`:

```kotlin
dependencies {
    implementation("com.github.BlackRandomCraft:wbchat-sdk-kotlin:main-SNAPSHOT")
}
```

> Вместо `main-SNAPSHOT` можно указать конкретный тег релиза или короткий хеш коммита.

### Вариант 3: Локальный Maven (`mavenLocal`)

Опубликуйте артефакт локально из корня репозитория `wbchat-sdk-kotlin`:

```bash
gradle publishToMavenLocal
```

Затем подключите его в своём проекте:

```kotlin
repositories {
    mavenCentral()
    mavenLocal()
}

dependencies {
    implementation("ru.blackrandcrf:wbchat-sdk-kotlin:0.1.0")
}
```

### Вариант 4: Composite Build (подключение исходников)

Удобно при совместной разработке или отладке SDK. В `settings.gradle.kts` вашего проекта укажите путь к локальной копии репозитория:

```kotlin
includeBuild("../wbchat-sdk-kotlin")
```

И добавьте зависимость в `build.gradle.kts`:

```kotlin
dependencies {
    implementation("ru.blackrandcrf:wbchat-sdk-kotlin:0.1.0")
}
```

## Быстрый старт (пример бота)

```kotlin
import kotlinx.coroutines.runBlocking
import ru.blackrandcrf.wbchat.*
import ru.blackrandcrf.wbchat.api.*
import ru.blackrandcrf.wbchat.models.*

fun main() = runBlocking {
    val token = System.getenv("WB_BOT_TOKEN")
        ?: error("Укажите токен бота в переменной окружения WB_BOT_TOKEN")

    val client = WbChatClient(
        WbChatConfig(
            token = token,
            maxRetriesOn429 = 3,
        )
    )

    client.use { bot ->
        val me = bot.getMe()
        println("Запущен бот: ${me.firstName} (@${me.username})")

        bot.updatesFlow().collect { update ->
            // Обработка входящих сообщений
            update.message?.let { msg ->
                when (msg.text) {
                    "/start" -> {
                        bot.sendMessage(
                            chatId = msg.chat.id,
                            text = "Привет! Я бот на <b>wbchat-sdk-kotlin</b>.",
                            parseMode = ParseMode.HTML,
                            replyMarkup = inlineKeyboard {
                                row {
                                    callback("Нажми меня", "ping", style = ButtonStyle.PRIMARY)
                                }
                            },
                        )
                    }
                }
            }

            // Обработка нажатий на inline-кнопки
            update.callbackQuery?.let { callback ->
                bot.answerCallbackQuery(
                    callbackQueryId = callback.id,
                    text = "Получено: ${callback.data}",
                )
                callback.message?.let { msg ->
                    bot.sendMessage(
                        chatId = msg.chat.id,
                        text = "Кнопка нажата пользователем ${callback.from.firstName}!",
                    )
                }
            }
        }
    }
}
```

## Клавиатуры (DSL)

```kotlin
import ru.blackrandcrf.wbchat.models.*

val inline = inlineKeyboard {
    row {
        callback("Подтвердить", "confirm", style = ButtonStyle.SUCCESS)
        url("Документация", "https://example.com")
    }
    row {
        copy("Скопировать код", "WB-1234")
        webApp("Открыть приложение", "https://app.example.com")
    }
}

val reply = replyKeyboard(resizeKeyboard = true, oneTimeKeyboard = true) {
    row {
        text("Меню", style = ButtonStyle.PRIMARY)
        contact("Отправить контакт")
    }
}
```

Для методов редактирования (`editMessageText`, `editMessageReplyMarkup`, `stopPoll`) используйте `inlineKeyboardMarkup { ... }`.

## Отправка файлов

```kotlin
import java.io.File
import ru.blackrandcrf.wbchat.models.InputFile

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

## Версионирование и релизы

Версия артефакта вычисляется автоматически из Git-тегов формата `vX.Y.Z` (без ручной правки файлов):

- Нет тегов → `0.1.0-SNAPSHOT`
- На теге `v0.1.0` → `0.1.0` (pre-release тег `v0.2.0-rc.1` → `0.2.0-rc.1`)
- Коммиты после тега `v0.1.0` → `0.1.1-SNAPSHOT` (после `v0.2.0-rc.1` → `0.2.0-SNAPSHOT`)

Проверить текущую версию локально или переопределить её вручную:

```bash
gradle -q printVersion
gradle publishToMavenLocal -Pversion=0.1.0
```

Публикация через GitHub Actions:

- Push в `main` (или ручной `workflow_dispatch`) публикует `*-SNAPSHOT` в `https://repo.blackrandcrf.ru/snapshots`.
- Push тега `vX.Y.Z` (например, `git tag v0.1.0 && git push origin v0.1.0`) публикует релиз в `https://repo.blackrandcrf.ru/releases` и создаёт GitHub Release с прикреплёнными JAR-файлами.
