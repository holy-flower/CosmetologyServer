package com.example.database.sign_up_service

import com.example.database.client.Clients
import com.example.database.employee.Employees
import com.example.database.service.Services
import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.select
import org.jetbrains.exposed.sql.transactions.transaction
import kotlin.math.E

object SignUpServices : Table("sign_up_service") {
    val signUpId = integer("id").autoIncrement()
    val signUpClient = long("client").references(Clients.clientId)
    val singUpEmployee = long("employee").references(Employees.employeeId)
    val signUpService = long("service").references(Services.serviceId)
    val signUpAdditional = varchar("additional", 30)
    val signUpStatus = varchar("status", 50)

    override val primaryKey = PrimaryKey(signUpId)

    fun insertSignUpService(signUpServiceDTO: SignUpServiceDTO) {
        transaction {
            val clientExists = Clients.select { Clients.clientId eq signUpServiceDTO.client }.any()
            if (!clientExists) {
                throw IllegalArgumentException("Client with ID ${signUpServiceDTO.client} does not exists")
            }

            val employeeExists = Employees.select { Employees.employeeId eq signUpServiceDTO.employee }.any()
            if (!employeeExists) {
                throw IllegalArgumentException("Employee with ID ${signUpServiceDTO.employee} does not exists")
            }

            val serviceExists = Services.select { Services.serviceId eq signUpServiceDTO.service }.any()
            if (!serviceExists) {
                throw IllegalArgumentException("Service with ID ${signUpServiceDTO.service} does not exists")
            }

            SignUpServices.insert {
                it[signUpClient] = signUpServiceDTO.client
                it[singUpEmployee] = signUpServiceDTO.employee
                it[signUpService] = signUpServiceDTO.service
                it[signUpAdditional] = signUpServiceDTO.additional
                it[signUpStatus] = signUpServiceDTO.status
            }
        }
    }
}