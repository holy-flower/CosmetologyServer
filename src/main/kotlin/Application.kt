package com.example

import io.ktor.server.application.*
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.http.*
import org.jetbrains.exposed.sql.Database

fun main() {
    try {
        Database.connect(
            url = "jdbc:postgresql://localhost:5433/cosmetologyDB",
            driver = "org.postgresql.Driver",
            user = "postgres",
            password = "1234"
        )

        println("Database initialization complete!")
    } catch (e: Exception) {
        println("Ошибка подключения к БД: ${e.message}")
        return
    }

    embeddedServer(Netty, port = 8080, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    configureSerialization()
    configureRouting()
}
