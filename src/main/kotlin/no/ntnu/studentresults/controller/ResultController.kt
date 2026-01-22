package no.ntnu.studentresults.controller

import io.ktor.http.HttpStatusCode
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import no.ntnu.studentresults.service.ResultService


fun Route.resultController(service: ResultService) {
    get("/exams") {
        val results = service.getExamResults()
        call.respond(results)
    }

    get("/stats") {
        val avg = service.calculateAverageGrade()
        val credits = service.calculateApprovedCredits()
        call.respond(mapOf("averageGrade" to avg, "approvedCredits" to credits))
    }

    post("/export") {
        try {
            val count = service.exportToStudentWeb()
            call.respond(mapOf("Exported" to count))
        } catch (e: Exception) {
            e.printStackTrace()
            call.respond(HttpStatusCode.InternalServerError, "Export failed: ${e.message}")
        }
    }

}
