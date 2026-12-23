package ru.blackrandcrf.wbchat.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Какие подарки чат принимает: подарков нет, все `false`.
 */
@Serializable
data class AcceptedGiftTypes(
    @SerialName("unlimited_gifts") val unlimitedGifts: Boolean,
    @SerialName("limited_gifts") val limitedGifts: Boolean,
    @SerialName("unique_gifts") val uniqueGifts: Boolean,
    @SerialName("premium_subscription") val premiumSubscription: Boolean,
    @SerialName("gifts_from_channels") val giftsFromChannels: Boolean,
)

/**
 * Фото чата: один файл в обоих размерах.
 */
@Serializable
data class ChatPhoto(
    @SerialName("small_file_id") val smallFileId: String,
    @SerialName("small_file_unique_id") val smallFileUniqueId: String,
    @SerialName("big_file_id") val bigFileId: String,
    @SerialName("big_file_unique_id") val bigFileUniqueId: String,
)

/**
 * Что участникам чата можно.
 */
@Serializable
data class ChatPermissions(
    @SerialName("can_send_messages") val canSendMessages: Boolean? = null,
    @SerialName("can_send_audios") val canSendAudios: Boolean? = null,
    @SerialName("can_send_documents") val canSendDocuments: Boolean? = null,
    @SerialName("can_send_photos") val canSendPhotos: Boolean? = null,
    @SerialName("can_send_videos") val canSendVideos: Boolean? = null,
    @SerialName("can_send_video_notes") val canSendVideoNotes: Boolean? = null,
    @SerialName("can_send_voice_notes") val canSendVoiceNotes: Boolean? = null,
    @SerialName("can_send_polls") val canSendPolls: Boolean? = null,
    @SerialName("can_send_other_messages") val canSendOtherMessages: Boolean? = null,
    @SerialName("can_add_web_page_previews") val canAddWebPagePreviews: Boolean? = null,
    @SerialName("can_change_info") val canChangeInfo: Boolean? = null,
    @SerialName("can_invite_users") val canInviteUsers: Boolean? = null,
    @SerialName("can_pin_messages") val canPinMessages: Boolean? = null,
    @SerialName("can_manage_topics") val canManageTopics: Boolean? = null,
)

/**
 * Чат. Поля после `title` приходят из `getChat`.
 */
@Serializable
data class Chat(
    val id: Long,
    val type: String,
    val title: String? = null,
    @SerialName("first_name") val firstName: String? = null,
    @SerialName("last_name") val lastName: String? = null,
    val username: String? = null,
    val description: String? = null,
    val permissions: ChatPermissions? = null,
    @SerialName("guard_bot") val guardBot: User? = null,
    @SerialName("invite_link") val inviteLink: String? = null,
    @SerialName("accent_color_id") val accentColorId: Int? = null,
    @SerialName("max_reaction_count") val maxReactionCount: Int? = null,
    @SerialName("accepted_gift_types") val acceptedGiftTypes: AcceptedGiftTypes? = null,
    @SerialName("is_forum") val isForum: Boolean? = null,
    val photo: ChatPhoto? = null,
    @SerialName("pinned_message") val pinnedMessage: Message? = null,
    @SerialName("linked_chat_id") val linkedChatId: Long? = null,
    @SerialName("slow_mode_delay") val slowModeDelay: Int? = null,
    @SerialName("join_by_request") val joinByRequest: Boolean? = null,
    @SerialName("join_to_send_messages") val joinToSendMessages: Boolean? = null,
    @SerialName("message_auto_delete_time") val messageAutoDeleteTime: Int? = null,
    @SerialName("has_protected_content") val hasProtectedContent: Boolean? = null,
    @SerialName("has_hidden_members") val hasHiddenMembers: Boolean? = null,
    @SerialName("has_visible_history") val hasVisibleHistory: Boolean? = null,
    @SerialName("sign_messages") val signMessages: Boolean? = null,
    @SerialName("available_reactions") val availableReactions: List<ReactionType>? = null,
)

/**
 * Место человека в чате; набор полей зависит от `status`.
 */
@Serializable
data class ChatMember(
    val status: String,
    val user: User,
    @SerialName("is_anonymous") val isAnonymous: Boolean? = null,
    @SerialName("custom_title") val customTitle: String? = null,
    @SerialName("can_be_edited") val canBeEdited: Boolean? = null,
    @SerialName("can_manage_chat") val canManageChat: Boolean? = null,
    @SerialName("can_post_messages") val canPostMessages: Boolean? = null,
    @SerialName("can_edit_messages") val canEditMessages: Boolean? = null,
    @SerialName("can_delete_messages") val canDeleteMessages: Boolean? = null,
    @SerialName("can_restrict_members") val canRestrictMembers: Boolean? = null,
    @SerialName("can_promote_members") val canPromoteMembers: Boolean? = null,
    @SerialName("can_manage_video_chats") val canManageVideoChats: Boolean? = null,
    @SerialName("can_post_stories") val canPostStories: Boolean? = null,
    @SerialName("can_edit_stories") val canEditStories: Boolean? = null,
    @SerialName("can_delete_stories") val canDeleteStories: Boolean? = null,
    @SerialName("can_send_welcome_messages") val canSendWelcomeMessages: Boolean? = null,
    @SerialName("is_member") val isMember: Boolean? = null,
    @SerialName("until_date") val untilDate: Long? = null,
    @SerialName("can_send_messages") val canSendMessages: Boolean? = null,
    @SerialName("can_send_audios") val canSendAudios: Boolean? = null,
    @SerialName("can_send_documents") val canSendDocuments: Boolean? = null,
    @SerialName("can_send_photos") val canSendPhotos: Boolean? = null,
    @SerialName("can_send_videos") val canSendVideos: Boolean? = null,
    @SerialName("can_send_video_notes") val canSendVideoNotes: Boolean? = null,
    @SerialName("can_send_voice_notes") val canSendVoiceNotes: Boolean? = null,
    @SerialName("can_send_polls") val canSendPolls: Boolean? = null,
    @SerialName("can_send_other_messages") val canSendOtherMessages: Boolean? = null,
    @SerialName("can_add_web_page_previews") val canAddWebPagePreviews: Boolean? = null,
    @SerialName("can_change_info") val canChangeInfo: Boolean? = null,
    @SerialName("can_invite_users") val canInviteUsers: Boolean? = null,
    @SerialName("can_pin_messages") val canPinMessages: Boolean? = null,
    @SerialName("can_manage_topics") val canManageTopics: Boolean? = null,
    @SerialName("can_react_to_messages") val canReactToMessages: Boolean? = null,
    @SerialName("can_edit_tag") val canEditTag: Boolean? = null,
    @SerialName("can_manage_tags") val canManageTags: Boolean? = null,
    val tag: String? = null,
)

/**
 * Ссылка-приглашение в чат.
 */
@Serializable
data class ChatInviteLink(
    @SerialName("invite_link") val inviteLink: String,
    val creator: User,
    @SerialName("creates_join_request") val createsJoinRequest: Boolean,
    @SerialName("is_primary") val isPrimary: Boolean,
    @SerialName("is_revoked") val isRevoked: Boolean,
    val name: String? = null,
    @SerialName("expire_date") val expireDate: Long? = null,
    @SerialName("member_limit") val memberLimit: Int? = null,
    @SerialName("pending_join_request_count") val pendingJoinRequestCount: Int? = null,
)

/**
 * Изменилось место человека в чате.
 */
@Serializable
data class ChatMemberUpdated(
    val chat: Chat,
    val from: User,
    val date: Long,
    @SerialName("old_chat_member") val oldChatMember: ChatMember,
    @SerialName("new_chat_member") val newChatMember: ChatMember,
    @SerialName("invite_link") val inviteLink: ChatInviteLink? = null,
    @SerialName("via_join_request") val viaJoinRequest: Boolean? = null,
)

/**
 * Заявка на вступление в чат.
 */
@Serializable
data class ChatJoinRequest(
    val chat: Chat,
    val from: User,
    @SerialName("user_chat_id") val userChatId: Long,
    val date: Long,
    @SerialName("invite_link") val inviteLink: ChatInviteLink? = null,
    @SerialName("query_id") val queryId: String? = null,
)

/**
 * Права администратора, о которых бот просит при назначении.
 */
@Serializable
data class ChatAdministratorRights(
    @SerialName("is_anonymous") val isAnonymous: Boolean = false,
    @SerialName("can_manage_chat") val canManageChat: Boolean = false,
    @SerialName("can_change_info") val canChangeInfo: Boolean = false,
    @SerialName("can_post_messages") val canPostMessages: Boolean = false,
    @SerialName("can_edit_messages") val canEditMessages: Boolean = false,
    @SerialName("can_delete_messages") val canDeleteMessages: Boolean = false,
    @SerialName("can_restrict_members") val canRestrictMembers: Boolean = false,
    @SerialName("can_invite_users") val canInviteUsers: Boolean = false,
    @SerialName("can_pin_messages") val canPinMessages: Boolean = false,
    @SerialName("can_promote_members") val canPromoteMembers: Boolean = false,
    @SerialName("can_manage_topics") val canManageTopics: Boolean = false,
    @SerialName("can_manage_tags") val canManageTags: Boolean = false,
    @SerialName("can_manage_video_chats") val canManageVideoChats: Boolean = false,
    @SerialName("can_post_stories") val canPostStories: Boolean = false,
    @SerialName("can_edit_stories") val canEditStories: Boolean = false,
    @SerialName("can_delete_stories") val canDeleteStories: Boolean = false,
)

/**
 * Тема форума.
 */
@Serializable
data class ForumTopic(
    @SerialName("message_thread_id") val messageThreadId: Long,
    val name: String,
    @SerialName("icon_color") val iconColor: Int,
    @SerialName("icon_custom_emoji_id") val iconCustomEmojiId: String? = null,
)
