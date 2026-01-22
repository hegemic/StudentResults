package no.ntnu.studentresults.repository

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import no.ntnu.studentresults.dto.ExamResultDto

class ExamRepository(
    private val httpClient: HttpClient,
    private val examUrl: String
) {
    suspend fun fetchResults(): List<ExamResultDto> {
        return httpClient.get(examUrl).body()
    }
}
