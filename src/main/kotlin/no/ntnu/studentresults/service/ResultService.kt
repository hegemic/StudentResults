package no.ntnu.studentresults.service

import no.ntnu.studentresults.dto.ExamResultDto
import no.ntnu.studentresults.dto.StudentWebResultDto
import no.ntnu.studentresults.repository.ExamRepository
import no.ntnu.studentresults.repository.StudentWebRepository

class ResultService(
    private val examRepository: ExamRepository,
    private val studentWebRepository: StudentWebRepository
) {
    suspend fun getExamResults(): List<ExamResultDto> = examRepository.fetchResults()

    suspend fun calculateAverageGrade(): Double {
        val results = examRepository.fetchResults()
        return results.map { it.grade.toInt() }.average()
    }

    suspend fun calculateApprovedCredits(): Double {
        val results = examRepository.fetchResults()
        return results
            .filter { it.grade.toInt() > 0 }         // bedre karakter enn 0 eller F
            .sumOf { it.credits.toDouble() }
    }

    suspend fun exportToStudentWeb(): Int {
        val examResults = examRepository.fetchResults()
        val mapped = examResults.map { it.toStudentWebDto() }
        studentWebRepository.postResults(mapped)
        return mapped.size
    }

    private fun ExamResultDto.toStudentWebDto(): StudentWebResultDto =
        StudentWebResultDto(
            id = studentId,
            name = "${firstName} ${lastName}",
            grade = convertGrade(grade),
            course = course,
            credits = credits
        )

    private fun convertGrade(numeric: String): String =
        when (numeric) {
            "5" -> "A"
            "4" -> "B"
            "3" -> "C"
            "2" -> "D"
            "1" -> "E"
            "0" -> "F"
            else -> error("Ugyldig karakter: $numeric")
        }
}
