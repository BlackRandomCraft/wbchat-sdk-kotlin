package ru.blackrandcrf.wbchat

import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.engine.mock.toByteArray
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpMethod
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import kotlinx.coroutines.test.runTest
import ru.blackrandcrf.wbchat.models.EditMessageResult
import ru.blackrandcrf.wbchat.models.InlineKeyboardButton
import ru.blackrandcrf.wbchat.models.InputFile
import ru.blackrandcrf.wbchat.models.ParseMode
import ru.blackrandcrf.wbchat.models.ReplyMarkup
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.test.assertTrue

class WbChatClientTest {

    private fun jsonHeaders() = headersOf(HttpHeaders.ContentType, ContentType.Application.Json.toString())

    @Test
    fun `getMe parses BotUser response`() = runTest {
        val engine = MockEngine { request ->
            assertEquals("https://chat.wb.ru/v3/api/bottest-token/getMe", request.url.toString())
            assertEquals(HttpMethod.Post, request.method)
            respond(
                content = """
                    {
                      "ok": true,
                      "result": {
                        "id": 1001,
                        "is_bot": true,
                        "first_name": "WB Test Bot",
                        "username": "wb_test_bot",
                        "can_join_groups": true,
                        "can_read_all_group_messages": false,
                        "can_take_calls": false,
                        "supports_inline_queries": true,
                        "can_connect_to_business": false,
                        "has_topics_enabled": false,
                        "allows_users_to_create_topics": false,
                        "has_topic_sidebar": false,
                        "can_manage_bots": false,
                        "supports_join_request_queries": false,
                        "supports_guest_queries": false,
                        "needs_inline_query_location": false,
                        "inline_feedback_share_denominator": 0,
                        "callback_query_mode": "default",
                        "has_main_web_app": false,
                        "pages_granted": false
                      }
                    }
                """.trimIndent(),
                status = HttpStatusCode.OK,
                headers = jsonHeaders(),
            )
        }

        val client = WbChatClient(WbChatConfig(token = "test-token"), HttpClient(engine))
        val me = client.getMe()

        assertEquals(1001L, me.id)
        assertEquals("WB Test Bot", me.firstName)
        assertEquals("wb_test_bot", me.username)
        assertTrue(me.supportsInlineQueries)
    }

    @Test
    fun `sendMessage sends JSON and parses Message`() = runTest {
        var capturedBody = ""
        val engine = MockEngine { request ->
            assertEquals("https://chat.wb.ru/v3/api/bottest-token/sendMessage", request.url.toString())
            capturedBody = request.body.toByteArray().decodeToString()
            respond(
                content = """
                    {
                      "ok": true,
                      "result": {
                        "message_id": 42,
                        "date": 1700000000,
                        "chat": { "id": 555, "type": "private", "first_name": "Ivan" },
                        "text": "Привет!"
                      }
                    }
                """.trimIndent(),
                status = HttpStatusCode.OK,
                headers = jsonHeaders(),
            )
        }

        val client = WbChatClient(WbChatConfig(token = "test-token"), HttpClient(engine))
        val msg = client.sendMessage(
            chatId = 555L,
            text = "Привет!",
            parseMode = ParseMode.HTML,
            replyMarkup = ReplyMarkup.inline(
                listOf(listOf(InlineKeyboardButton(text = "OK", callbackData = "ok")))
            ),
        )

        assertEquals(42L, msg.messageId)
        assertEquals(555L, msg.chat.id)
        assertEquals("Привет!", msg.text)
        assertTrue(capturedBody.contains("\"parse_mode\":\"HTML\""))
        assertTrue(capturedBody.contains("\"callback_data\":\"ok\""))
    }

    @Test
    fun `editMessageText handles both Message and Boolean`() = runTest {
        var callCount = 0
        val engine = MockEngine {
            callCount++
            val body = if (callCount == 1) {
                """
                {
                  "ok": true,
                  "result": {
                    "message_id": 10,
                    "date": 1700000000,
                    "chat": { "id": 1, "type": "private" },
                    "text": "Updated"
                  }
                }
                """.trimIndent()
            } else {
                """{ "ok": true, "result": true }"""
            }
            respond(body, HttpStatusCode.OK, jsonHeaders())
        }

        val client = WbChatClient(WbChatConfig(token = "test-token"), HttpClient(engine))

        val first = client.editMessageText(text = "Updated", chatId = 1L, messageId = 10L)
        val edited = assertIs<EditMessageResult.EditedMessage>(first)
        assertEquals("Updated", edited.message.text)

        val second = client.editMessageText(text = "Updated inline", inlineMessageId = "inl-1")
        val inline = assertIs<EditMessageResult.InlineSuccess>(second)
        assertTrue(inline.success)
    }

    @Test
    fun `sendPhoto uploads multipart bytes`() = runTest {
        var contentType = ""
        val engine = MockEngine { request ->
            assertEquals("https://chat.wb.ru/v3/api/bottest-token/sendPhoto", request.url.toString())
            contentType = request.body.contentType?.toString() ?: ""
            respond(
                content = """
                    {
                      "ok": true,
                      "result": {
                        "message_id": 99,
                        "date": 1700000001,
                        "chat": { "id": 777, "type": "private" }
                      }
                    }
                """.trimIndent(),
                status = HttpStatusCode.OK,
                headers = jsonHeaders(),
            )
        }

        val client = WbChatClient(WbChatConfig(token = "test-token"), HttpClient(engine))
        val msg = client.sendPhoto(
            chatId = 777L,
            photo = InputFile.fromBytes(byteArrayOf(1, 2, 3), "pic.png", "image/png"),
            caption = "Фото",
        )

        assertEquals(99L, msg.messageId)
        assertTrue(contentType.startsWith("multipart/form-data"))
    }

    @Test
    fun `downloadFile fetches binary bytes`() = runTest {
        val expected = byteArrayOf(10, 20, 30, 40)
        val engine = MockEngine { request ->
            assertEquals("https://chat.wb.ru/v3/api/file/bottest-token/photos/1.jpg", request.url.toString())
            assertEquals(HttpMethod.Get, request.method)
            respond(
                content = expected,
                status = HttpStatusCode.OK,
                headers = headersOf(HttpHeaders.ContentType, ContentType.Application.OctetStream.toString()),
            )
        }

        val client = WbChatClient(WbChatConfig(token = "test-token"), HttpClient(engine))
        val bytes = client.downloadFile("photos/1.jpg")
        assertContentEquals(expected, bytes)
    }

    @Test
    fun `API failure throws WbChatApiException with retryAfter`() = runTest {
        val engine = MockEngine {
            respond(
                content = """
                    {
                      "ok": false,
                      "error_code": 429,
                      "description": "Too Many Requests",
                      "parameters": { "retry_after": 5 }
                    }
                """.trimIndent(),
                status = HttpStatusCode.TooManyRequests,
                headers = jsonHeaders(),
            )
        }

        val client = WbChatClient(WbChatConfig(token = "test-token"), HttpClient(engine))
        val ex = assertFailsWith<WbChatApiException> {
            client.getMe()
        }
        assertEquals(429, ex.errorCode)
        assertEquals(5, ex.retryAfter)
        assertTrue(ex.isRateLimited)
    }

    @Test
    fun `parseWebhookUpdate validates secret token`() {
        val client = WbChatClient("test-token")
        val payload = """
            {
              "update_id": 123,
              "message": {
                "message_id": 1,
                "date": 1700000000,
                "chat": { "id": 10, "type": "private" },
                "text": "/start"
              }
            }
        """.trimIndent()

        val update = client.parseWebhookUpdate(
            body = payload,
            secretTokenHeader = "my-secret",
            expectedSecretToken = "my-secret",
        )
        assertEquals(123L, update.updateId)
        assertEquals("/start", update.message?.text)

        assertFailsWith<WbChatApiException> {
            client.parseWebhookUpdate(
                body = payload,
                secretTokenHeader = "wrong",
                expectedSecretToken = "my-secret",
            )
        }
    }
}
