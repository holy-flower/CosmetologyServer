package com.example.database.client

import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.select
import org.jetbrains.exposed.sql.transactions.transaction

object Clients : Table("clients") {
    val clientId = long("id").autoIncrement()
    val clientName = varchar("name", 30)
    val clientEmail = varchar("email", 30)
    val clientBirthday = varchar("birthday", 30)
    val clientPhone = varchar("number", 30)
    val clientPassword = varchar("password", 30)

    override val primaryKey = PrimaryKey(clientId)

    fun insert(clientDTO: ClientDTO) {
        transaction {
            insert {
                it[clientName] = clientDTO.name
                it[clientEmail] = clientDTO.email
                it[clientBirthday] = clientDTO.birthday
                it[clientPhone] = clientDTO.phone
                it[clientPassword] = clientDTO.password
            } get clientId
        }
    }

    fun fetchClient(emailValue: String): ClientDTO? {
        return try {
            transaction {
                Clients.select { Clients.clientEmail eq emailValue}.singleOrNull()?.let { row ->
                    ClientDTO(
                        id = row[clientId],
                        name = row[clientName],
                        email = row[clientEmail],
                        birthday = row[clientBirthday],
                        phone = row[clientPhone],
                        password = row[clientPassword]
                    )
                }
            }
        } catch (e: Exception) {
            null
        }
    }

}