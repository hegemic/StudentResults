package no.ntnu.studentresults

import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.*
import io.ktor.server.routing.*
import io.ktor.server.response.*
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation as ClientContentNegotiation
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation as ServerContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.request.receive
import no.ntnu.studentresults.controller.resultController
import no.ntnu.studentresults.dto.StudentWebResultDto
import no.ntnu.studentresults.repository.ExamRepository
import no.ntnu.studentresults.repository.StudentWebRepository
import no.ntnu.studentresults.service.ResultService

fun main() {
    embeddedServer(Netty, port = 8080) {
        module()
    }.start(wait = true)
}

fun Application.module() {
    install(ServerContentNegotiation) {
        json()
    }

    val httpClient = HttpClient(CIO) {
        install(ClientContentNegotiation) {
            json()
        }
    }

    val examUrl = "https://prod-186.westeurope.logic.azure.com:443/workflows/06880382ee624631bc606a6a696da08d/triggers/manual/paths/invoke?api-version=2016-10-01&sp=%2Ftriggers%2Fmanual%2Frun&sv=1.0&sig=7LckfprHZlymnntWv0sLNCauY3KppOIPzsQVpGEwzKM"
    val studentWebUrl = "https://prod-243.westeurope.logic.azure.com:443/workflows/677567ef7c184baba8da1b6ab7d1a063/triggers/manual/paths/invoke?api-version=2016-10-01&sp=%2Ftriggers%2Fmanual%2Frun&sv=1.0&sig=BFgRpRUaouzldGZjtJKJ6NLBYVDaz8fnZVKp_hOBXsU"
//    val studentWebUrl = "http://localhost:8080/studentweb-mock"

    val examRepository = ExamRepository(
        httpClient = httpClient,
        examUrl = examUrl
    )

    val studentWebRepository = StudentWebRepository(
        httpClient = httpClient,
        studentWebUrl = studentWebUrl
    )

    val resultService = ResultService(examRepository, studentWebRepository)

    routing {
        resultController(resultService)

        post("/studentweb-mock") {
            val body = call.receive<List<StudentWebResultDto>>()
            println("Received in mock: $body")
            call.respond(HttpStatusCode.OK)
        }

    }
}
