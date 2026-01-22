package no.ntnu.studentresults.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ExamResultDto(
    @SerialName("COURSE")
    val course: String,

    @SerialName("CREDITS")
    val credits: String,

    @SerialName("FIRSTNAME")
    val firstName: String,

    @SerialName("LASTNAME")
    val lastName: String,

    @SerialName("GRADE")
    val grade: String,

    @SerialName("ROOOM")
    val room: String,

    @SerialName("STUDENTID")
    val studentId: Int
)