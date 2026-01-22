package no.ntnu.studentresults.repository

import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import no.ntnu.studentresults.dto.StudentWebResultDto
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.isSuccess

class StudentWebRepository(
    private val httpClient: HttpClient,
    private val studentWebUrl: String
) {
    suspend fun postResults(results: List<StudentWebResultDto>) {
        val response: HttpResponse = httpClient.post(studentWebUrl) {
            contentType(ContentType.Application.Json)
            setBody(results)
        }

        if (!response.status.isSuccess()) {
            val responseBody = runCatching { response.bodyAsText() }.getOrElse { "could not read body: ${it.message}" }

            // ville byttet til call.application.log eller SLF4J hvis jeg hadde mer tid
            println(
                "StudentWeb POST failed. " +
                        "status=${response.status.value} " +
                        "url=$studentWebUrl " +
                        "responseBody=$responseBody"
            )

            throw RuntimeException("StudentWeb POST failed with HTTP ${response.status.value}")
        }
    }
}
