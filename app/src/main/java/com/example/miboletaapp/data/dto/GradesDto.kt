package com.example.miboletaapp.data.dto

import com.example.miboletaapp.domain.model.AttendanceStatus
import com.google.gson.annotations.SerializedName

data class GradesResponse(
    @SerializedName("assignments") val assignments: List<AssignmentDto>?,
    @SerializedName("submissions") val submissions: List<SubmissionDto>?,
    @SerializedName("exams") val exams: List<ExamDto>?,
    @SerializedName("examResults") val examResults: List<ExamResultDto>?,
    @SerializedName("attendances") val attendances: List<AttendanceDto>?,
    @SerializedName("lessons") val lessons: List<LessonDto>?,
    @SerializedName("customGrades") val customGrades: List<CustomGradeDto>?
)

data class AssignmentDto(
    @SerializedName("id") val id: String?,
    @SerializedName("title") val title: String?,
    @SerializedName("description") val description: String?,
    @SerializedName("dueDate") val dueDate: String?,
    @SerializedName("maxPoints") val maxPoints: Double?,
    @SerializedName("maxScore") val maxScore: Double?
) {
    val maxPointsValue: Double get() = maxPoints ?: maxScore ?: 100.0
}

data class SubmissionDto(
    @SerializedName("id") val id: String?,
    @SerializedName("assignmentId") val assignmentId: String?,
    @SerializedName("score") val score: Double? = null,
    @SerializedName("grade") val grade: Double? = null,
    @SerializedName("points") val points: Double? = null,
    @SerializedName("mark") val mark: Double? = null,
    @SerializedName("value") val value: Double? = null,
    @SerializedName("feedback") val feedback: String?,
    @SerializedName("submittedAt") val submittedAt: String?
) {
    val scoreValue: Double?
        get() = score ?: grade ?: points ?: mark ?: value
}

data class ExamDto(
    @SerializedName("id") val id: String?,
    @SerializedName("title") val title: String?,
    @SerializedName("date") val date: String?,
    @SerializedName("maxPoints") val maxPoints: Double?,
    @SerializedName("maxScore") val maxScore: Double?
) {
    val maxPointsValue: Double get() = maxPoints ?: maxScore ?: 100.0
}

data class ExamResultDto(
    @SerializedName("id") val id: String?,
    @SerializedName("examId") val examId: String?,
    @SerializedName("score") val score: Double? = null,
    @SerializedName("grade") val grade: Double? = null,
    @SerializedName("points") val points: Double? = null,
    @SerializedName("mark") val mark: Double? = null,
    @SerializedName("value") val value: Double? = null
) {
    val scoreValue: Double?
        get() = score ?: grade ?: points ?: mark ?: value
}

data class AttendanceDto(
    @SerializedName("id") val id: String?,
    @SerializedName("lessonId") val lessonId: String?,
    @SerializedName("status") val status: AttendanceStatus?,
    @SerializedName("excuseReason") val excuseReason: String?,
    @SerializedName("excuseStatus") val excuseStatus: String?,
    @SerializedName("lesson") val lesson: LessonDto?
)

data class LessonDto(
    @SerializedName("id") val id: String?,
    @SerializedName("number") val number: Int?,
    @SerializedName("title") val title: String?,
    @SerializedName("unit") val unit: String?
)

data class CustomGradeDto(
    @SerializedName("id") val id: String?,
    @SerializedName("title") val title: String?,
    @SerializedName("score") val score: Double? = null,
    @SerializedName("grade") val grade: Double? = null,
    @SerializedName("points") val points: Double? = null,
    @SerializedName("mark") val mark: Double? = null,
    @SerializedName("value") val value: Double? = null,
    @SerializedName("weight") val weight: Double?
) {
    val scoreValue: Double?
        get() = score ?: grade ?: points ?: mark ?: value
}
