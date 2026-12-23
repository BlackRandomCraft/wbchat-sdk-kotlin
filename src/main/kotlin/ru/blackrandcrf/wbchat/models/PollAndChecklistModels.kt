package ru.blackrandcrf.wbchat.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Что опрос показывает рядом с текстом: одно поле из перечисленных.
 */
@Serializable
data class PollMedia(
    val animation: Animation? = null,
    val audio: Audio? = null,
    val document: Document? = null,
    val link: Link? = null,
    val location: Location? = null,
    val photo: List<PhotoSize>? = null,
    val sticker: Sticker? = null,
    val video: Video? = null,
)

/**
 * Ответ в опросе.
 */
@Serializable
data class PollOption(
    val text: String,
    @SerialName("text_entities") val textEntities: List<MessageEntity>? = null,
    @SerialName("persistent_id") val persistentId: String,
    @SerialName("voter_count") val voterCount: Int,
    val media: PollMedia? = null,
)

/**
 * Опрос: в сообщении и в обновлении `poll`.
 */
@Serializable
data class Poll(
    val id: String,
    val question: String,
    @SerialName("question_entities") val questionEntities: List<MessageEntity>? = null,
    val options: List<PollOption>,
    @SerialName("total_voter_count") val totalVoterCount: Int,
    @SerialName("is_closed") val isClosed: Boolean,
    @SerialName("is_anonymous") val isAnonymous: Boolean,
    val type: String,
    @SerialName("allows_multiple_answers") val allowsMultipleAnswers: Boolean,
    @SerialName("correct_option_ids") val correctOptionIds: List<Int>? = null,
    @SerialName("allows_revoting") val allowsRevoting: Boolean,
    val description: String? = null,
    @SerialName("description_entities") val descriptionEntities: List<MessageEntity>? = null,
    val media: PollMedia? = null,
    @SerialName("members_only") val membersOnly: Boolean,
    val explanation: String? = null,
    @SerialName("explanation_entities") val explanationEntities: List<MessageEntity>? = null,
    @SerialName("explanation_media") val explanationMedia: PollMedia? = null,
    @SerialName("close_date") val closeDate: Long? = null,
)

/**
 * Голос в открытом опросе бота.
 */
@Serializable
data class PollAnswer(
    @SerialName("poll_id") val pollId: String,
    val user: User,
    @SerialName("option_ids") val optionIds: List<Int>,
    @SerialName("option_persistent_ids") val optionPersistentIds: List<String>,
)

/**
 * Что опрос покажет рядом с текстом при отправке.
 */
@Serializable
data class InputPollMedia(
    val type: String,
    val media: String? = null,
    val latitude: Double? = null,
    val longitude: Double? = null,
    @SerialName("horizontal_accuracy") val horizontalAccuracy: Double? = null,
    val url: String? = null,
    val width: Int? = null,
    val height: Int? = null,
    val duration: Int? = null,
    val title: String? = null,
    val performer: String? = null,
)

/**
 * Ответ опроса в вызове `sendPoll`.
 */
@Serializable
data class InputPollOption(
    val text: String,
    @SerialName("text_parse_mode") val textParseMode: String? = null,
    @SerialName("text_entities") val textEntities: List<MessageEntity>? = null,
    val media: InputPollMedia? = null,
)

/**
 * Задача списка.
 */
@Serializable
data class ChecklistTask(
    val id: Int,
    val text: String,
    @SerialName("text_entities") val textEntities: List<MessageEntity>? = null,
    @SerialName("completed_by_user") val completedByUser: User? = null,
    @SerialName("completion_date") val completionDate: Long? = null,
)

/**
 * Список задач.
 */
@Serializable
data class Checklist(
    val title: String,
    @SerialName("title_entities") val titleEntities: List<MessageEntity>? = null,
    val tasks: List<ChecklistTask>,
    @SerialName("others_can_add_tasks") val othersCanAddTasks: Boolean? = null,
    @SerialName("others_can_mark_tasks_as_done") val othersCanMarkTasksAsDone: Boolean? = null,
)

/**
 * Задачи списка отмечены выполненными или снова не выполненными.
 */
@Serializable
data class ChecklistTasksDone(
    @SerialName("checklist_message") val checklistMessage: Message? = null,
    @SerialName("marked_as_done_task_ids") val markedAsDoneTaskIds: List<Int>? = null,
    @SerialName("marked_as_not_done_task_ids") val markedAsNotDoneTaskIds: List<Int>? = null,
)

/**
 * В список добавлены задачи.
 */
@Serializable
data class ChecklistTasksAdded(
    @SerialName("checklist_message") val checklistMessage: Message? = null,
    val tasks: List<ChecklistTask>,
)

/**
 * Задача списка в вызове `sendChecklist` / `editMessageChecklist`.
 */
@Serializable
data class InputChecklistTask(
    val id: Int,
    val text: String,
    @SerialName("parse_mode") val parseMode: String? = null,
    @SerialName("text_entities") val textEntities: List<MessageEntity>? = null,
)

/**
 * Список задач в вызове `sendChecklist` / `editMessageChecklist`.
 */
@Serializable
data class InputChecklist(
    val title: String,
    @SerialName("parse_mode") val parseMode: String? = null,
    @SerialName("title_entities") val titleEntities: List<MessageEntity>? = null,
    val tasks: List<InputChecklistTask>,
    @SerialName("others_can_add_tasks") val othersCanAddTasks: Boolean? = null,
    @SerialName("others_can_mark_tasks_as_done") val othersCanMarkTasksAsDone: Boolean? = null,
)
