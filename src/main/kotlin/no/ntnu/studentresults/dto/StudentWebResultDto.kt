package no.ntnu.studentresults.dto

import kotlinx.serialization.Serializable

@Serializable
data class StudentWebResultDto(
    val id: Int,
    val name: String,
    val grade: String,
    val course: String,
    val credits: String
)