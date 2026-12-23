package ru.blackrandcrf.wbchat

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import ru.blackrandcrf.wbchat.models.BotAccessSettings
import ru.blackrandcrf.wbchat.models.BotCommand
import ru.blackrandcrf.wbchat.models.BotCommandScope
import ru.blackrandcrf.wbchat.models.BotUser
import ru.blackrandcrf.wbchat.models.CallsAccess
import ru.blackrandcrf.wbchat.models.ChatAdministratorRights
import ru.blackrandcrf.wbchat.models.InputFile
import ru.blackrandcrf.wbchat.models.InputProfilePhoto
import ru.blackrandcrf.wbchat.models.MenuButton
import ru.blackrandcrf.wbchat.models.MyDescription
import ru.blackrandcrf.wbchat.models.MyName
import ru.blackrandcrf.wbchat.models.MyShortDescription

@Serializable
private data class SetMyCommandsRequest(
    val commands: List<BotCommand>,
    val scope: BotCommandScope? = null,
    @SerialName("language_code") val languageCode: String? = null,
)

@Serializable
private data class ScopeAndLanguageRequest(
    val scope: BotCommandScope? = null,
    @SerialName("language_code") val languageCode: String? = null,
)

@Serializable
private data class SetChatMenuButtonRequest(
    @SerialName("menu_button") val menuButton: MenuButton? = null,
    @SerialName("chat_id") val chatId: Long? = null,
)

@Serializable
private data class GetChatMenuButtonRequest(
    @SerialName("chat_id") val chatId: Long? = null,
)

@Serializable
private data class SetMySettingsRequest(
    @SerialName("supports_inline_queries") val supportsInlineQueries: Boolean? = null,
    @SerialName("inline_query_placeholder") val inlineQueryPlaceholder: String? = null,
    @SerialName("inline_feedback") val inlineFeedback: Boolean? = null,
    @SerialName("inline_feedback_share_denominator") val inlineFeedbackShareDenominator: Int? = null,
    @SerialName("needs_inline_query_location") val needsInlineQueryLocation: Boolean? = null,
    @SerialName("can_join_groups") val canJoinGroups: Boolean? = null,
    @SerialName("can_read_all_group_messages") val canReadAllGroupMessages: Boolean? = null,
    @SerialName("supports_guest_queries") val supportsGuestQueries: Boolean? = null,
    @SerialName("supports_join_request_queries") val supportsJoinRequestQueries: Boolean? = null,
    @SerialName("has_topics_enabled") val hasTopicsEnabled: Boolean? = null,
    @SerialName("allows_users_to_create_topics") val allowsUsersToCreateTopics: Boolean? = null,
    @SerialName("has_topic_sidebar") val hasTopicSidebar: Boolean? = null,
    @SerialName("callback_query_mode") val callbackQueryMode: String? = null,
    @SerialName("main_web_app_url") val mainWebAppUrl: String? = null,
    @SerialName("main_web_app_in_attachment_menu") val mainWebAppInAttachmentMenu: Boolean? = null,
)

@Serializable
private data class SetMyWebAppRequest(
    @SerialName("short_name") val shortName: String,
    val url: String? = null,
)

@Serializable
private data class SetMyGameRequest(
    @SerialName("short_name") val shortName: String,
    val url: String? = null,
    val title: String? = null,
    val description: String? = null,
    val photo: String? = null,
)

@Serializable
private data class SetMyNameRequest(
    val name: String? = null,
    @SerialName("language_code") val languageCode: String? = null,
)

@Serializable
private data class SetMyDescriptionRequest(
    val description: String? = null,
    @SerialName("language_code") val languageCode: String? = null,
)

@Serializable
private data class SetMyShortDescriptionRequest(
    @SerialName("short_description") val shortDescription: String? = null,
    @SerialName("language_code") val languageCode: String? = null,
)

@Serializable
private data class LanguageCodeRequest(
    @SerialName("language_code") val languageCode: String? = null,
)

@Serializable
private data class SetMyProfilePhotoRequest(
    val photo: InputProfilePhoto,
)

@Serializable
private data class SetMyDefaultAdministratorRightsRequest(
    val rights: ChatAdministratorRights? = null,
    @SerialName("for_channels") val forChannels: Boolean? = null,
)

@Serializable
private data class GetMyDefaultAdministratorRightsRequest(
    @SerialName("for_channels") val forChannels: Boolean? = null,
)

@Serializable
private data class SetMyCallsRequest(
    val enabled: Boolean? = null,
)

@Serializable
private data class ManagedBotUserRequest(
    @SerialName("user_id") val userId: Long,
)

@Serializable
private data class SetManagedBotAccessSettingsRequest(
    @SerialName("user_id") val userId: Long,
    @SerialName("is_access_restricted") val isAccessRestricted: Boolean,
    @SerialName("added_user_ids") val addedUserIds: List<Long>? = null,
)

/** Кто бот (`getMe`). */
suspend fun WbChatClient.getMe(): BotUser = postEmpty("getMe")

/** Задаёт список команд бота (`setMyCommands`). */
suspend fun WbChatClient.setMyCommands(
    commands: List<BotCommand>,
    scope: BotCommandScope? = null,
    languageCode: String? = null,
): Boolean = postJson(
    "setMyCommands",
    SetMyCommandsRequest(commands = commands, scope = scope, languageCode = languageCode),
)

/** Убирает команды бота (`deleteMyCommands`). */
suspend fun WbChatClient.deleteMyCommands(
    scope: BotCommandScope? = null,
    languageCode: String? = null,
): Boolean = postJson(
    "deleteMyCommands",
    ScopeAndLanguageRequest(scope = scope, languageCode = languageCode),
)

/** Команды бота так, как их держит сервис (`getMyCommands`). */
suspend fun WbChatClient.getMyCommands(
    scope: BotCommandScope? = null,
    languageCode: String? = null,
): List<BotCommand> = postJson(
    "getMyCommands",
    ScopeAndLanguageRequest(scope = scope, languageCode = languageCode),
)

/** Задаёт кнопку меню бота (`setChatMenuButton`). */
suspend fun WbChatClient.setChatMenuButton(
    menuButton: MenuButton? = null,
    chatId: Long? = null,
): Boolean = postJson(
    "setChatMenuButton",
    SetChatMenuButtonRequest(menuButton = menuButton, chatId = chatId),
)

/** Кнопка меню бота (`getChatMenuButton`). */
suspend fun WbChatClient.getChatMenuButton(
    chatId: Long? = null,
): MenuButton = postJson(
    "getChatMenuButton",
    GetChatMenuButtonRequest(chatId = chatId),
)

/** Настройки бота (`setMySettings`). */
suspend fun WbChatClient.setMySettings(
    supportsInlineQueries: Boolean? = null,
    inlineQueryPlaceholder: String? = null,
    inlineFeedback: Boolean? = null,
    inlineFeedbackShareDenominator: Int? = null,
    needsInlineQueryLocation: Boolean? = null,
    canJoinGroups: Boolean? = null,
    canReadAllGroupMessages: Boolean? = null,
    supportsGuestQueries: Boolean? = null,
    supportsJoinRequestQueries: Boolean? = null,
    hasTopicsEnabled: Boolean? = null,
    allowsUsersToCreateTopics: Boolean? = null,
    hasTopicSidebar: Boolean? = null,
    callbackQueryMode: String? = null,
    mainWebAppUrl: String? = null,
    mainWebAppInAttachmentMenu: Boolean? = null,
): Boolean = postJson(
    "setMySettings",
    SetMySettingsRequest(
        supportsInlineQueries = supportsInlineQueries,
        inlineQueryPlaceholder = inlineQueryPlaceholder,
        inlineFeedback = inlineFeedback,
        inlineFeedbackShareDenominator = inlineFeedbackShareDenominator,
        needsInlineQueryLocation = needsInlineQueryLocation,
        canJoinGroups = canJoinGroups,
        canReadAllGroupMessages = canReadAllGroupMessages,
        supportsGuestQueries = supportsGuestQueries,
        supportsJoinRequestQueries = supportsJoinRequestQueries,
        hasTopicsEnabled = hasTopicsEnabled,
        allowsUsersToCreateTopics = allowsUsersToCreateTopics,
        hasTopicSidebar = hasTopicSidebar,
        callbackQueryMode = callbackQueryMode,
        mainWebAppUrl = mainWebAppUrl,
        mainWebAppInAttachmentMenu = mainWebAppInAttachmentMenu,
    ),
)

/** Задаёт страницу бота с коротким именем (`setMyWebApp`). */
suspend fun WbChatClient.setMyWebApp(
    shortName: String,
    url: String? = null,
): Boolean = postJson(
    "setMyWebApp",
    SetMyWebAppRequest(shortName = shortName, url = url),
)

/** Заводит игру бота с коротким именем или убирает её (`setMyGame`). */
suspend fun WbChatClient.setMyGame(
    shortName: String,
    url: String? = null,
    title: String? = null,
    description: String? = null,
    photo: InputFile? = null,
): Boolean {
    if (photo != null && photo.isUpload()) {
        return postMultipart("setMyGame") {
            append("short_name", shortName)
            url?.let { append("url", it) }
            title?.let { append("title", it) }
            description?.let { append("description", it) }
            appendInputFile("photo", photo)
        }
    }
    val photoStr = when (photo) {
        is InputFile.FileId -> photo.fileId
        is InputFile.Url -> photo.url
        else -> null
    }
    return postJson(
        "setMyGame",
        SetMyGameRequest(
            shortName = shortName,
            url = url,
            title = title,
            description = description,
            photo = photoStr,
        ),
    )
}

/** Задаёт имя бота (`setMyName`). */
suspend fun WbChatClient.setMyName(
    name: String? = null,
    languageCode: String? = null,
): Boolean = postJson("setMyName", SetMyNameRequest(name = name, languageCode = languageCode))

/** Имя бота (`getMyName`). */
suspend fun WbChatClient.getMyName(languageCode: String? = null): MyName =
    postJson("getMyName", LanguageCodeRequest(languageCode = languageCode))

/** Задаёт описание бота (`setMyDescription`). */
suspend fun WbChatClient.setMyDescription(
    description: String? = null,
    languageCode: String? = null,
): Boolean = postJson(
    "setMyDescription",
    SetMyDescriptionRequest(description = description, languageCode = languageCode),
)

/** Описание бота (`getMyDescription`). */
suspend fun WbChatClient.getMyDescription(languageCode: String? = null): MyDescription =
    postJson("getMyDescription", LanguageCodeRequest(languageCode = languageCode))

/** Задаёт короткое описание бота (`setMyShortDescription`). */
suspend fun WbChatClient.setMyShortDescription(
    shortDescription: String? = null,
    languageCode: String? = null,
): Boolean = postJson(
    "setMyShortDescription",
    SetMyShortDescriptionRequest(shortDescription = shortDescription, languageCode = languageCode),
)

/** Короткое описание бота (`getMyShortDescription`). */
suspend fun WbChatClient.getMyShortDescription(languageCode: String? = null): MyShortDescription =
    postJson("getMyShortDescription", LanguageCodeRequest(languageCode = languageCode))

/** Задаёт свою картинку бота (`setMyProfilePhoto`). */
suspend fun WbChatClient.setMyProfilePhoto(photo: InputProfilePhoto): Boolean =
    postJson("setMyProfilePhoto", SetMyProfilePhotoRequest(photo = photo))

/** Задаёт свою картинку бота из [InputFile] (`setMyProfilePhoto`). */
suspend fun WbChatClient.setMyProfilePhoto(photo: InputFile): Boolean = when (photo) {
    is InputFile.FileId -> setMyProfilePhoto(InputProfilePhoto(type = "static", photo = photo.fileId))
    is InputFile.Url -> setMyProfilePhoto(InputProfilePhoto(type = "static", photo = photo.url))
    is InputFile.Bytes, is InputFile.LocalFile -> postMultipart("setMyProfilePhoto") {
        val partName = "profile_photo"
        val profileJson = json.encodeToString(InputProfilePhoto(type = "static", photo = "attach://$partName"))
        append("photo", profileJson)
        appendInputFile(partName, photo)
    }
}

/** Убирает картинку бота (`removeMyProfilePhoto`). */
suspend fun WbChatClient.removeMyProfilePhoto(): Boolean =
    postEmpty("removeMyProfilePhoto")

/** Права, о которых бот просит, когда его делают администратором (`setMyDefaultAdministratorRights`). */
suspend fun WbChatClient.setMyDefaultAdministratorRights(
    rights: ChatAdministratorRights? = null,
    forChannels: Boolean? = null,
): Boolean = postJson(
    "setMyDefaultAdministratorRights",
    SetMyDefaultAdministratorRightsRequest(rights = rights, forChannels = forChannels),
)

/** Права, о которых бот просит (`getMyDefaultAdministratorRights`). */
suspend fun WbChatClient.getMyDefaultAdministratorRights(
    forChannels: Boolean? = null,
): ChatAdministratorRights = postJson(
    "getMyDefaultAdministratorRights",
    GetMyDefaultAdministratorRightsRequest(forChannels = forChannels),
)

/** Вход бота в сервер звонков (`getCallsAccess`). */
suspend fun WbChatClient.getCallsAccess(): CallsAccess =
    postEmpty("getCallsAccess")

/** Бот сам включает или выключает правило «принимает звонки» (`setMyCalls`). */
suspend fun WbChatClient.setMyCalls(enabled: Boolean? = null): Boolean =
    postJson("setMyCalls", SetMyCallsRequest(enabled = enabled))

/** Токен бота, которым управляет этот бот (`getManagedBotToken`). */
suspend fun WbChatClient.getManagedBotToken(userId: Long): String =
    postJson("getManagedBotToken", ManagedBotUserRequest(userId = userId))

/** Выдаёт управляемому боту новый токен (`replaceManagedBotToken`). */
suspend fun WbChatClient.replaceManagedBotToken(userId: Long): String =
    postJson("replaceManagedBotToken", ManagedBotUserRequest(userId = userId))

/** Кто может пользоваться управляемым ботом (`getManagedBotAccessSettings`). */
suspend fun WbChatClient.getManagedBotAccessSettings(userId: Long): BotAccessSettings =
    postJson("getManagedBotAccessSettings", ManagedBotUserRequest(userId = userId))

/** Задаёт, кто может пользоваться управляемым ботом (`setManagedBotAccessSettings`). */
suspend fun WbChatClient.setManagedBotAccessSettings(
    userId: Long,
    isAccessRestricted: Boolean,
    addedUserIds: List<Long>? = null,
): Boolean = postJson(
    "setManagedBotAccessSettings",
    SetManagedBotAccessSettingsRequest(
        userId = userId,
        isAccessRestricted = isAccessRestricted,
        addedUserIds = addedUserIds,
    ),
)
