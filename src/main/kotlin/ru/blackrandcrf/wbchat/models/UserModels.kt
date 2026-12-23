package ru.blackrandcrf.wbchat.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Человек или бот.
 */
@Serializable
data class User(
    val id: Long,
    @SerialName("is_bot") val isBot: Boolean,
    @SerialName("first_name") val firstName: String,
    @SerialName("last_name") val lastName: String? = null,
    val username: String? = null,
    @SerialName("is_premium") val isPremium: Boolean? = null,
    @SerialName("added_to_attachment_menu") val addedToAttachmentMenu: Boolean? = null,
)

/**
 * Сам бот, как его показывает `getMe`.
 */
@Serializable
data class BotUser(
    val id: Long,
    @SerialName("is_bot") val isBot: Boolean,
    @SerialName("first_name") val firstName: String,
    @SerialName("last_name") val lastName: String? = null,
    val username: String? = null,
    @SerialName("is_premium") val isPremium: Boolean? = null,
    @SerialName("added_to_attachment_menu") val addedToAttachmentMenu: Boolean? = null,
    @SerialName("can_join_groups") val canJoinGroups: Boolean,
    @SerialName("can_read_all_group_messages") val canReadAllGroupMessages: Boolean,
    @SerialName("can_take_calls") val canTakeCalls: Boolean,
    @SerialName("supports_inline_queries") val supportsInlineQueries: Boolean,
    @SerialName("can_connect_to_business") val canConnectToBusiness: Boolean,
    @SerialName("has_topics_enabled") val hasTopicsEnabled: Boolean,
    @SerialName("allows_users_to_create_topics") val allowsUsersToCreateTopics: Boolean,
    @SerialName("has_topic_sidebar") val hasTopicSidebar: Boolean,
    @SerialName("can_manage_bots") val canManageBots: Boolean,
    @SerialName("supports_join_request_queries") val supportsJoinRequestQueries: Boolean,
    @SerialName("supports_guest_queries") val supportsGuestQueries: Boolean,
    @SerialName("needs_inline_query_location") val needsInlineQueryLocation: Boolean,
    @SerialName("inline_query_placeholder") val inlineQueryPlaceholder: String? = null,
    @SerialName("inline_feedback_share_denominator") val inlineFeedbackShareDenominator: Int,
    @SerialName("callback_query_mode") val callbackQueryMode: String,
    @SerialName("has_main_web_app") val hasMainWebApp: Boolean,
    @SerialName("pages_key") val pagesKey: String? = null,
    @SerialName("pages_granted") val pagesGranted: Boolean,
) {
    fun toUser(): User = User(
        id = id,
        isBot = isBot,
        firstName = firstName,
        lastName = lastName,
        username = username,
        isPremium = isPremium,
        addedToAttachmentMenu = addedToAttachmentMenu,
    )
}

/**
 * Кто может пользоваться управляемым ботом.
 */
@Serializable
data class BotAccessSettings(
    @SerialName("is_access_restricted") val isAccessRestricted: Boolean,
    @SerialName("added_users") val addedUsers: List<User>? = null,
)

/**
 * Ответ `getMyName`.
 */
@Serializable
data class MyName(
    val name: String,
)

/**
 * Ответ `getMyDescription`.
 */
@Serializable
data class MyDescription(
    val description: String,
)

/**
 * Ответ `getMyShortDescription`.
 */
@Serializable
data class MyShortDescription(
    @SerialName("short_description") val shortDescription: String,
)

/**
 * Вход бота в сервер звонков.
 */
@Serializable
data class CallsAccess(
    val token: String,
    val expires: Long,
    val server: String,
)
