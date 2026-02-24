package com.example.database.service

import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.transactions.transaction

object Services : Table("service") {
    val serviceId = long("id").autoIncrement()
    val serviceTitle = varchar("title", 30)
    val serviceCategory = varchar("category", 30)
    val serviceDescription = varchar("description", 30)
    val servicePrice = double("price")
    val serviceDuration = double("duration")
    val serviceEvaluation = double("evaluation")

    override val primaryKey = PrimaryKey(serviceId)

    fun insert(serviceDTO: ServiceDTO) {
        transaction {
            insert {
                it[serviceTitle] = serviceDTO.title
                it[serviceCategory] = serviceDTO.category
                it[serviceDescription] = serviceDTO.description
                it[servicePrice] = serviceDTO.price
                it[serviceDuration] = serviceDTO.duration
                it[serviceEvaluation] = serviceDTO.evaluation
            } get serviceId
        }
    }
}