package com.example.plugins

import com.example.models.Message // Імпорт нашої моделі
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        // Ендпоінт, що повертає один JSON-об'єкт
        get("/api/hello") {
            val message = Message(id = 1, text = "Hello, Ktor REST API!")
            call.respond(message) // Ktor автоматично перетворить це в JSON
        }

        // Ендпоінт, що повертає JSON-масив (список)
        get("/api/messages") {
            val messages = listOf(
                Message(id = 101, text = "Це перше повідомлення"),
                Message(id = 102, text = "Це друге повідомлення"),
                Message(id = 103, text = "Це 3")
            )
            call.respond(messages) // Ktor перетворить список у JSON-масив
        }
    }
}