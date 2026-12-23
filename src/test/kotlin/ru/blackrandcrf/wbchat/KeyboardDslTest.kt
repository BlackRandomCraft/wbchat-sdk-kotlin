package ru.blackrandcrf.wbchat

import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.boolean
import kotlinx.serialization.json.int
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import ru.blackrandcrf.wbchat.models.ButtonStyle
import ru.blackrandcrf.wbchat.models.CallbackGame
import ru.blackrandcrf.wbchat.models.CopyTextButton
import ru.blackrandcrf.wbchat.models.InlineKeyboardButton
import ru.blackrandcrf.wbchat.models.InlineKeyboardMarkup
import ru.blackrandcrf.wbchat.models.KeyboardButton
import ru.blackrandcrf.wbchat.models.LoginUrl
import ru.blackrandcrf.wbchat.models.ReplyMarkup
import ru.blackrandcrf.wbchat.models.RequestManagedBot
import ru.blackrandcrf.wbchat.models.WebAppInfo
import ru.blackrandcrf.wbchat.models.inlineKeyboard
import ru.blackrandcrf.wbchat.models.inlineKeyboardMarkup
import ru.blackrandcrf.wbchat.models.replyKeyboard
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class KeyboardDslTest {

    private val json = Json {
        ignoreUnknownKeys = true
        encodeDefaults = false
        explicitNulls = false
    }

    @Test
    fun `inlineKeyboard builds ReplyMarkup with rows and all button types`() {
        val customBtn = InlineKeyboardButton(text = "Custom", callbackData = "custom_cb")

        val markup: ReplyMarkup = inlineKeyboard {
            row {
                callback(
                    text = "Confirm",
                    data = "confirm:1",
                    style = ButtonStyle.SUCCESS,
                    iconCustomEmojiId = "pack_emoji1",
                )
                url(
                    text = "Docs",
                    url = "https://example.com",
                    style = ButtonStyle.PRIMARY,
                )
            }
            row {
                webApp(text = "Open App", url = "https://app.example.com", disabled = true)
                copy(text = "Copy Code", copyText = "WB-1234", style = ButtonStyle.DANGER)
            }
            row {
                switchInline(text = "Share", query = "hello")
                switchInlineCurrentChat(text = "Here")
            }
            row {
                login(
                    text = "Login",
                    url = "https://auth.example.com",
                    forwardText = "Login to site",
                    botUsername = "my_bot",
                    requestWriteAccess = true,
                )
                game(text = "Play")
                button(customBtn)
            }
        }

        val rows = markup.inlineKeyboard
        assertNotNull(rows)
        assertNull(markup.keyboard)
        assertEquals(4, rows.size)

        assertEquals(2, rows[0].size)
        assertEquals(
            InlineKeyboardButton(
                text = "Confirm",
                callbackData = "confirm:1",
                style = "success",
                iconCustomEmojiId = "pack_emoji1",
            ),
            rows[0][0],
        )
        assertEquals(
            InlineKeyboardButton(
                text = "Docs",
                url = "https://example.com",
                style = "primary",
            ),
            rows[0][1],
        )

        assertEquals(2, rows[1].size)
        assertEquals(
            InlineKeyboardButton(
                text = "Open App",
                webApp = WebAppInfo("https://app.example.com"),
                disabled = true,
            ),
            rows[1][0],
        )
        assertEquals(
            InlineKeyboardButton(
                text = "Copy Code",
                copyText = CopyTextButton("WB-1234"),
                style = "danger",
            ),
            rows[1][1],
        )

        assertEquals(2, rows[2].size)
        assertEquals(
            InlineKeyboardButton(text = "Share", switchInlineQuery = "hello"),
            rows[2][0],
        )
        assertEquals(
            InlineKeyboardButton(text = "Here", switchInlineQueryCurrentChat = ""),
            rows[2][1],
        )

        assertEquals(3, rows[3].size)
        assertEquals(
            InlineKeyboardButton(
                text = "Login",
                loginUrl = LoginUrl(
                    url = "https://auth.example.com",
                    forwardText = "Login to site",
                    botUsername = "my_bot",
                    requestWriteAccess = true,
                ),
            ),
            rows[3][0],
        )
        assertEquals(
            InlineKeyboardButton(text = "Play", callbackGame = CallbackGame()),
            rows[3][1],
        )
        assertEquals(customBtn, rows[3][2])
    }

    @Test
    fun `inlineKeyboardMarkup builds InlineKeyboardMarkup and serializes to JSON`() {
        val markup: InlineKeyboardMarkup = inlineKeyboardMarkup {
            row {
                callback("OK", "ok", style = ButtonStyle.PRIMARY, iconCustomEmojiId = "set_1")
                copy("Copy", "SECRET")
            }
            row {
                webApp("MiniApp", "https://mini.example.com")
            }
        }

        assertEquals(2, markup.inlineKeyboard.size)

        val encoded = json.encodeToString(markup)
        val parsed = json.parseToJsonElement(encoded).jsonObject
        val rowsJson = parsed["inline_keyboard"]!!.jsonArray
        assertEquals(2, rowsJson.size)

        val firstBtn = rowsJson[0].jsonArray[0].jsonObject
        assertEquals("OK", firstBtn["text"]!!.jsonPrimitive.content)
        assertEquals("ok", firstBtn["callback_data"]!!.jsonPrimitive.content)
        assertEquals("primary", firstBtn["style"]!!.jsonPrimitive.content)
        assertEquals("set_1", firstBtn["icon_custom_emoji_id"]!!.jsonPrimitive.content)

        val copyBtn = rowsJson[0].jsonArray[1].jsonObject
        assertEquals("SECRET", copyBtn["copy_text"]!!.jsonObject["text"]!!.jsonPrimitive.content)

        val webAppBtn = rowsJson[1].jsonArray[0].jsonObject
        assertEquals("https://mini.example.com", webAppBtn["web_app"]!!.jsonObject["url"]!!.jsonPrimitive.content)
    }

    @Test
    fun `replyKeyboard builds ReplyMarkup with options and all button types`() {
        val customBtn = KeyboardButton(text = "Extra")

        val markup: ReplyMarkup = replyKeyboard(
            resizeKeyboard = true,
            oneTimeKeyboard = false,
            isPersistent = true,
            inputFieldPlaceholder = "Выберите действие...",
            selective = true,
        ) {
            row {
                text("Menu", style = ButtonStyle.PRIMARY, iconCustomEmojiId = "menu_1")
                contact("Share Contact", style = ButtonStyle.SUCCESS)
            }
            row {
                location("Share Location")
                webApp("Portal", "https://portal.example.com", style = ButtonStyle.DANGER)
            }
            row {
                requestManagedBot(
                    text = "Create Bot",
                    requestId = 42,
                    suggestedName = "Helper",
                    suggestedUsername = "helper_bot",
                )
                button(customBtn)
            }
        }

        assertNull(markup.inlineKeyboard)
        assertEquals(true, markup.resizeKeyboard)
        assertEquals(false, markup.oneTimeKeyboard)
        assertEquals(true, markup.isPersistent)
        assertEquals("Выберите действие...", markup.inputFieldPlaceholder)
        assertEquals(true, markup.selective)

        val rows = markup.keyboard
        assertNotNull(rows)
        assertEquals(3, rows.size)

        assertEquals(
            KeyboardButton(text = "Menu", style = "primary", iconCustomEmojiId = "menu_1"),
            rows[0][0],
        )
        assertEquals(
            KeyboardButton(text = "Share Contact", requestContact = true, style = "success"),
            rows[0][1],
        )
        assertEquals(
            KeyboardButton(text = "Share Location", requestLocation = true),
            rows[1][0],
        )
        assertEquals(
            KeyboardButton(text = "Portal", webApp = WebAppInfo("https://portal.example.com"), style = "danger"),
            rows[1][1],
        )
        assertEquals(
            KeyboardButton(
                text = "Create Bot",
                requestManagedBot = RequestManagedBot(
                    requestId = 42,
                    suggestedName = "Helper",
                    suggestedUsername = "helper_bot",
                ),
            ),
            rows[2][0],
        )
        assertEquals(customBtn, rows[2][1])

        val encoded = json.encodeToString(markup)
        val parsed = json.parseToJsonElement(encoded).jsonObject
        assertTrue(parsed["resize_keyboard"]!!.jsonPrimitive.boolean)
        assertEquals("Выберите действие...", parsed["input_field_placeholder"]!!.jsonPrimitive.content)
        val managedBotJson = parsed["keyboard"]!!.jsonArray[2].jsonArray[0].jsonObject["request_managed_bot"]!!.jsonObject
        assertEquals(42, managedBotJson["request_id"]!!.jsonPrimitive.int)
        assertEquals("Helper", managedBotJson["suggested_name"]!!.jsonPrimitive.content)
        assertEquals("helper_bot", managedBotJson["suggested_username"]!!.jsonPrimitive.content)
    }
}
