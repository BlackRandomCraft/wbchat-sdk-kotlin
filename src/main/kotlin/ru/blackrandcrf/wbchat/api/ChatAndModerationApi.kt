package ru.blackrandcrf.wbchat

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import ru.blackrandcrf.wbchat.models.Chat
import ru.blackrandcrf.wbchat.models.ChatInviteLink
import ru.blackrandcrf.wbchat.models.ChatMember
import ru.blackrandcrf.wbchat.models.ChatPermissions
import ru.blackrandcrf.wbchat.models.ForumTopic
import ru.blackrandcrf.wbchat.models.JoinRequestDecision
import ru.blackrandcrf.wbchat.models.Sticker
import ru.blackrandcrf.wbchat.models.WebAppInfo

@Serializable
private data class ChatIdRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("request_key") val requestKey: String? = null,
)

@Serializable
private data class GetChatAdministratorsRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("return_bots") val returnBots: Boolean? = null,
)

@Serializable
private data class ChatUserRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("user_id") val userId: Long,
    @SerialName("request_key") val requestKey: String? = null,
)

@Serializable
private data class BanChatMemberRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("user_id") val userId: Long,
    @SerialName("until_date") val untilDate: Long? = null,
    @SerialName("revoke_messages") val revokeMessages: Boolean? = null,
    @SerialName("request_key") val requestKey: String? = null,
)

@Serializable
private data class UnbanChatMemberRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("user_id") val userId: Long,
    @SerialName("only_if_banned") val onlyIfBanned: Boolean? = null,
    @SerialName("request_key") val requestKey: String? = null,
)

@Serializable
private data class RestrictChatMemberRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("user_id") val userId: Long,
    val permissions: ChatPermissions,
    @SerialName("until_date") val untilDate: Long? = null,
    @SerialName("use_independent_chat_permissions") val useIndependentChatPermissions: Boolean? = null,
    @SerialName("request_key") val requestKey: String? = null,
)

@Serializable
private data class SetChatPermissionsRequest(
    @SerialName("chat_id") val chatId: Long,
    val permissions: ChatPermissions,
    @SerialName("use_independent_chat_permissions") val useIndependentChatPermissions: Boolean? = null,
    @SerialName("request_key") val requestKey: String? = null,
)

@Serializable
private data class PromoteChatMemberRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("user_id") val userId: Long,
    @SerialName("is_anonymous") val isAnonymous: Boolean? = null,
    @SerialName("can_manage_chat") val canManageChat: Boolean? = null,
    @SerialName("can_change_info") val canChangeInfo: Boolean? = null,
    @SerialName("can_post_messages") val canPostMessages: Boolean? = null,
    @SerialName("can_edit_messages") val canEditMessages: Boolean? = null,
    @SerialName("can_delete_messages") val canDeleteMessages: Boolean? = null,
    @SerialName("can_restrict_members") val canRestrictMembers: Boolean? = null,
    @SerialName("can_invite_users") val canInviteUsers: Boolean? = null,
    @SerialName("can_pin_messages") val canPinMessages: Boolean? = null,
    @SerialName("can_promote_members") val canPromoteMembers: Boolean? = null,
    @SerialName("can_manage_topics") val canManageTopics: Boolean? = null,
    @SerialName("can_manage_tags") val canManageTags: Boolean? = null,
    @SerialName("can_manage_video_chats") val canManageVideoChats: Boolean? = null,
    @SerialName("custom_title") val customTitle: String? = null,
    @SerialName("request_key") val requestKey: String? = null,
)

@Serializable
private data class SetChatMemberTagRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("user_id") val userId: Long,
    val tag: String? = null,
    @SerialName("request_key") val requestKey: String? = null,
)

@Serializable
private data class SetChatAdministratorCustomTitleRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("user_id") val userId: Long,
    @SerialName("custom_title") val customTitle: String,
    @SerialName("request_key") val requestKey: String? = null,
)

@Serializable
private data class PinChatMessageRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("message_id") val messageId: Long,
    @SerialName("disable_notification") val disableNotification: Boolean? = null,
    @SerialName("request_key") val requestKey: String? = null,
)

@Serializable
private data class UnpinChatMessageRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("message_id") val messageId: Long,
    @SerialName("request_key") val requestKey: String? = null,
)

@Serializable
private data class AnswerChatJoinRequestQueryRequest(
    @SerialName("query_id") val queryId: String,
    val result: String,
    @SerialName("request_key") val requestKey: String? = null,
)

@Serializable
private data class SendChatJoinRequestWebAppRequest(
    @SerialName("query_id") val queryId: String,
    @SerialName("web_app") val webApp: WebAppInfo,
    @SerialName("request_key") val requestKey: String? = null,
)

@Serializable
private data class CreateChatInviteLinkRequest(
    @SerialName("chat_id") val chatId: Long,
    val name: String? = null,
    @SerialName("expire_date") val expireDate: Long? = null,
    @SerialName("member_limit") val memberLimit: Int? = null,
    @SerialName("creates_join_request") val createsJoinRequest: Boolean? = null,
    @SerialName("request_key") val requestKey: String? = null,
)

@Serializable
private data class EditChatInviteLinkRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("invite_link") val inviteLink: String,
    val name: String? = null,
    @SerialName("expire_date") val expireDate: Long? = null,
    @SerialName("member_limit") val memberLimit: Int? = null,
    @SerialName("creates_join_request") val createsJoinRequest: Boolean? = null,
    @SerialName("request_key") val requestKey: String? = null,
)

@Serializable
private data class RevokeChatInviteLinkRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("invite_link") val inviteLink: String,
    @SerialName("request_key") val requestKey: String? = null,
)

@Serializable
private data class CreateForumTopicRequest(
    @SerialName("chat_id") val chatId: Long,
    val name: String,
    @SerialName("icon_color") val iconColor: Int? = null,
    @SerialName("icon_custom_emoji_id") val iconCustomEmojiId: String? = null,
    @SerialName("request_key") val requestKey: String? = null,
)

@Serializable
private data class EditForumTopicRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("message_thread_id") val messageThreadId: Long,
    val name: String? = null,
    @SerialName("icon_custom_emoji_id") val iconCustomEmojiId: String? = null,
    @SerialName("request_key") val requestKey: String? = null,
)

@Serializable
private data class ForumTopicRequest(
    @SerialName("chat_id") val chatId: Long,
    @SerialName("message_thread_id") val messageThreadId: Long,
    @SerialName("request_key") val requestKey: String? = null,
)

@Serializable
private data class EditGeneralForumTopicRequest(
    @SerialName("chat_id") val chatId: Long,
    val name: String,
    @SerialName("request_key") val requestKey: String? = null,
)

// --- Чат и участники ---

/** Описание чата, где состоит бот (`getChat`). */
suspend fun WbChatClient.getChat(chatId: Long): Chat =
    postJson("getChat", ChatIdRequest(chatId = chatId))

/** Место одного человека в чате (`getChatMember`). */
suspend fun WbChatClient.getChatMember(chatId: Long, userId: Long): ChatMember =
    postJson("getChatMember", ChatUserRequest(chatId = chatId, userId = userId))

/** Владелец и администраторы, не больше 100 (`getChatAdministrators`). */
suspend fun WbChatClient.getChatAdministrators(
    chatId: Long,
    returnBots: Boolean? = null,
): List<ChatMember> = postJson(
    "getChatAdministrators",
    GetChatAdministratorsRequest(chatId = chatId, returnBots = returnBots),
)

/** Сколько людей в чате (`getChatMemberCount`). */
suspend fun WbChatClient.getChatMemberCount(chatId: Long): Int =
    postJson("getChatMemberCount", ChatIdRequest(chatId = chatId))

// --- Модерация ---

/** Банит человека в чате (`banChatMember`). */
suspend fun WbChatClient.banChatMember(
    chatId: Long,
    userId: Long,
    untilDate: Long? = null,
    revokeMessages: Boolean? = null,
    requestKey: String? = null,
): Boolean = postJson(
    "banChatMember",
    BanChatMemberRequest(
        chatId = chatId,
        userId = userId,
        untilDate = untilDate,
        revokeMessages = revokeMessages,
        requestKey = requestKey,
    ),
)

/** Снимает бан (`unbanChatMember`). */
suspend fun WbChatClient.unbanChatMember(
    chatId: Long,
    userId: Long,
    onlyIfBanned: Boolean? = null,
    requestKey: String? = null,
): Boolean = postJson(
    "unbanChatMember",
    UnbanChatMemberRequest(
        chatId = chatId,
        userId = userId,
        onlyIfBanned = onlyIfBanned,
        requestKey = requestKey,
    ),
)

/** Ограничивает человека (`restrictChatMember`). */
suspend fun WbChatClient.restrictChatMember(
    chatId: Long,
    userId: Long,
    permissions: ChatPermissions,
    untilDate: Long? = null,
    useIndependentChatPermissions: Boolean? = null,
    requestKey: String? = null,
): Boolean = postJson(
    "restrictChatMember",
    RestrictChatMemberRequest(
        chatId = chatId,
        userId = userId,
        permissions = permissions,
        untilDate = untilDate,
        useIndependentChatPermissions = useIndependentChatPermissions,
        requestKey = requestKey,
    ),
)

/** Меняет права участников чата по умолчанию (`setChatPermissions`). */
suspend fun WbChatClient.setChatPermissions(
    chatId: Long,
    permissions: ChatPermissions,
    useIndependentChatPermissions: Boolean? = null,
    requestKey: String? = null,
): Boolean = postJson(
    "setChatPermissions",
    SetChatPermissionsRequest(
        chatId = chatId,
        permissions = permissions,
        useIndependentChatPermissions = useIndependentChatPermissions,
        requestKey = requestKey,
    ),
)

/** Назначает администратором или возвращает в участники (`promoteChatMember`). */
suspend fun WbChatClient.promoteChatMember(
    chatId: Long,
    userId: Long,
    isAnonymous: Boolean? = null,
    canManageChat: Boolean? = null,
    canChangeInfo: Boolean? = null,
    canPostMessages: Boolean? = null,
    canEditMessages: Boolean? = null,
    canDeleteMessages: Boolean? = null,
    canRestrictMembers: Boolean? = null,
    canInviteUsers: Boolean? = null,
    canPinMessages: Boolean? = null,
    canPromoteMembers: Boolean? = null,
    canManageTopics: Boolean? = null,
    canManageTags: Boolean? = null,
    canManageVideoChats: Boolean? = null,
    customTitle: String? = null,
    requestKey: String? = null,
): Boolean = postJson(
    "promoteChatMember",
    PromoteChatMemberRequest(
        chatId = chatId,
        userId = userId,
        isAnonymous = isAnonymous,
        canManageChat = canManageChat,
        canChangeInfo = canChangeInfo,
        canPostMessages = canPostMessages,
        canEditMessages = canEditMessages,
        canDeleteMessages = canDeleteMessages,
        canRestrictMembers = canRestrictMembers,
        canInviteUsers = canInviteUsers,
        canPinMessages = canPinMessages,
        canPromoteMembers = canPromoteMembers,
        canManageTopics = canManageTopics,
        canManageTags = canManageTags,
        canManageVideoChats = canManageVideoChats,
        customTitle = customTitle,
        requestKey = requestKey,
    ),
)

/** Задаёт тег участника, не администратора (`setChatMemberTag`). */
suspend fun WbChatClient.setChatMemberTag(
    chatId: Long,
    userId: Long,
    tag: String? = null,
    requestKey: String? = null,
): Boolean = postJson(
    "setChatMemberTag",
    SetChatMemberTagRequest(chatId = chatId, userId = userId, tag = tag, requestKey = requestKey),
)

/** Задаёт звание администратора (`setChatAdministratorCustomTitle`). */
suspend fun WbChatClient.setChatAdministratorCustomTitle(
    chatId: Long,
    userId: Long,
    customTitle: String,
    requestKey: String? = null,
): Boolean = postJson(
    "setChatAdministratorCustomTitle",
    SetChatAdministratorCustomTitleRequest(
        chatId = chatId,
        userId = userId,
        customTitle = customTitle,
        requestKey = requestKey,
    ),
)

/** Закрепляет сообщение (`pinChatMessage`). */
suspend fun WbChatClient.pinChatMessage(
    chatId: Long,
    messageId: Long,
    disableNotification: Boolean? = null,
    requestKey: String? = null,
): Boolean = postJson(
    "pinChatMessage",
    PinChatMessageRequest(
        chatId = chatId,
        messageId = messageId,
        disableNotification = disableNotification,
        requestKey = requestKey,
    ),
)

/** Снимает закрепление с сообщения (`unpinChatMessage`). */
suspend fun WbChatClient.unpinChatMessage(
    chatId: Long,
    messageId: Long,
    requestKey: String? = null,
): Boolean = postJson(
    "unpinChatMessage",
    UnpinChatMessageRequest(chatId = chatId, messageId = messageId, requestKey = requestKey),
)

/** Снимает все закрепы, которые видит бот (`unpinAllChatMessages`). */
suspend fun WbChatClient.unpinAllChatMessages(
    chatId: Long,
    requestKey: String? = null,
): Boolean = postJson("unpinAllChatMessages", ChatIdRequest(chatId = chatId, requestKey = requestKey))

/** Принимает заявку на вступление (`approveChatJoinRequest`). */
suspend fun WbChatClient.approveChatJoinRequest(
    chatId: Long,
    userId: Long,
    requestKey: String? = null,
): Boolean = postJson(
    "approveChatJoinRequest",
    ChatUserRequest(chatId = chatId, userId = userId, requestKey = requestKey),
)

/** Отклоняет заявку на вступление (`declineChatJoinRequest`). */
suspend fun WbChatClient.declineChatJoinRequest(
    chatId: Long,
    userId: Long,
    requestKey: String? = null,
): Boolean = postJson(
    "declineChatJoinRequest",
    ChatUserRequest(chatId = chatId, userId = userId, requestKey = requestKey),
)

/** Решает заявку, о которой бот-страж чата получил запрос (`answerChatJoinRequestQuery`). */
suspend fun WbChatClient.answerChatJoinRequestQuery(
    queryId: String,
    result: JoinRequestDecision,
    requestKey: String? = null,
): Boolean = postJson(
    "answerChatJoinRequestQuery",
    AnswerChatJoinRequestQueryRequest(
        queryId = queryId,
        result = result.value,
        requestKey = requestKey,
    ),
)

/** Показывает тому, кто просится в чат, страницу бота-стража до решения (`sendChatJoinRequestWebApp`). */
suspend fun WbChatClient.sendChatJoinRequestWebApp(
    queryId: String,
    webApp: WebAppInfo,
    requestKey: String? = null,
): Boolean = postJson(
    "sendChatJoinRequestWebApp",
    SendChatJoinRequestWebAppRequest(queryId = queryId, webApp = webApp, requestKey = requestKey),
)

/** Создаёт ссылку-приглашение (`createChatInviteLink`). */
suspend fun WbChatClient.createChatInviteLink(
    chatId: Long,
    name: String? = null,
    expireDate: Long? = null,
    memberLimit: Int? = null,
    createsJoinRequest: Boolean? = null,
    requestKey: String? = null,
): ChatInviteLink = postJson(
    "createChatInviteLink",
    CreateChatInviteLinkRequest(
        chatId = chatId,
        name = name,
        expireDate = expireDate,
        memberLimit = memberLimit,
        createsJoinRequest = createsJoinRequest,
        requestKey = requestKey,
    ),
)

/** Меняет ссылку-приглашение (`editChatInviteLink`). */
suspend fun WbChatClient.editChatInviteLink(
    chatId: Long,
    inviteLink: String,
    name: String? = null,
    expireDate: Long? = null,
    memberLimit: Int? = null,
    createsJoinRequest: Boolean? = null,
    requestKey: String? = null,
): ChatInviteLink = postJson(
    "editChatInviteLink",
    EditChatInviteLinkRequest(
        chatId = chatId,
        inviteLink = inviteLink,
        name = name,
        expireDate = expireDate,
        memberLimit = memberLimit,
        createsJoinRequest = createsJoinRequest,
        requestKey = requestKey,
    ),
)

/** Отзывает ссылку-приглашение (`revokeChatInviteLink`). */
suspend fun WbChatClient.revokeChatInviteLink(
    chatId: Long,
    inviteLink: String,
    requestKey: String? = null,
): ChatInviteLink = postJson(
    "revokeChatInviteLink",
    RevokeChatInviteLinkRequest(chatId = chatId, inviteLink = inviteLink, requestKey = requestKey),
)

/** Заменяет главную ссылку чата новой и отдаёт её (`exportChatInviteLink`). */
suspend fun WbChatClient.exportChatInviteLink(
    chatId: Long,
    requestKey: String? = null,
): String = postJson("exportChatInviteLink", ChatIdRequest(chatId = chatId, requestKey = requestKey))

// --- Темы форума ---

/** Создаёт тему форума (`createForumTopic`). */
suspend fun WbChatClient.createForumTopic(
    chatId: Long,
    name: String,
    iconColor: Int? = null,
    iconCustomEmojiId: String? = null,
    requestKey: String? = null,
): ForumTopic = postJson(
    "createForumTopic",
    CreateForumTopicRequest(
        chatId = chatId,
        name = name,
        iconColor = iconColor,
        iconCustomEmojiId = iconCustomEmojiId,
        requestKey = requestKey,
    ),
)

/** Меняет название или эмодзи темы (`editForumTopic`). */
suspend fun WbChatClient.editForumTopic(
    chatId: Long,
    messageThreadId: Long,
    name: String? = null,
    iconCustomEmojiId: String? = null,
    requestKey: String? = null,
): Boolean = postJson(
    "editForumTopic",
    EditForumTopicRequest(
        chatId = chatId,
        messageThreadId = messageThreadId,
        name = name,
        iconCustomEmojiId = iconCustomEmojiId,
        requestKey = requestKey,
    ),
)

/** Закрывает тему (`closeForumTopic`). */
suspend fun WbChatClient.closeForumTopic(
    chatId: Long,
    messageThreadId: Long,
    requestKey: String? = null,
): Boolean = postJson(
    "closeForumTopic",
    ForumTopicRequest(chatId = chatId, messageThreadId = messageThreadId, requestKey = requestKey),
)

/** Открывает тему снова (`reopenForumTopic`). */
suspend fun WbChatClient.reopenForumTopic(
    chatId: Long,
    messageThreadId: Long,
    requestKey: String? = null,
): Boolean = postJson(
    "reopenForumTopic",
    ForumTopicRequest(chatId = chatId, messageThreadId = messageThreadId, requestKey = requestKey),
)

/** Удаляет тему со всеми её сообщениями (`deleteForumTopic`). */
suspend fun WbChatClient.deleteForumTopic(
    chatId: Long,
    messageThreadId: Long,
    requestKey: String? = null,
): Boolean = postJson(
    "deleteForumTopic",
    ForumTopicRequest(chatId = chatId, messageThreadId = messageThreadId, requestKey = requestKey),
)

/** Переименовывает тему General (`editGeneralForumTopic`). */
suspend fun WbChatClient.editGeneralForumTopic(
    chatId: Long,
    name: String,
    requestKey: String? = null,
): Boolean = postJson(
    "editGeneralForumTopic",
    EditGeneralForumTopicRequest(chatId = chatId, name = name, requestKey = requestKey),
)

/** Закрывает тему General (`closeGeneralForumTopic`). */
suspend fun WbChatClient.closeGeneralForumTopic(
    chatId: Long,
    requestKey: String? = null,
): Boolean = postJson("closeGeneralForumTopic", ChatIdRequest(chatId = chatId, requestKey = requestKey))

/** Открывает тему General снова (`reopenGeneralForumTopic`). */
suspend fun WbChatClient.reopenGeneralForumTopic(
    chatId: Long,
    requestKey: String? = null,
): Boolean = postJson("reopenGeneralForumTopic", ChatIdRequest(chatId = chatId, requestKey = requestKey))

/** Скрывает тему General (`hideGeneralForumTopic`). */
suspend fun WbChatClient.hideGeneralForumTopic(
    chatId: Long,
    requestKey: String? = null,
): Boolean = postJson("hideGeneralForumTopic", ChatIdRequest(chatId = chatId, requestKey = requestKey))

/** Показывает тему General снова (`unhideGeneralForumTopic`). */
suspend fun WbChatClient.unhideGeneralForumTopic(
    chatId: Long,
    requestKey: String? = null,
): Boolean = postJson("unhideGeneralForumTopic", ChatIdRequest(chatId = chatId, requestKey = requestKey))

/** Стикеры, которые годятся значком темы (`getForumTopicIconStickers`). */
suspend fun WbChatClient.getForumTopicIconStickers(): List<Sticker> =
    postEmpty("getForumTopicIconStickers")
