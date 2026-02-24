package com.example.database.employee

import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.select
import org.jetbrains.exposed.sql.transactions.transaction

object Employees : Table("employees") {
    val employeeId = long("id").autoIncrement()
    val employeeName = varchar("name", 30)
    val employeeEmail = varchar("email", 30)
    val employeePhone = varchar("number", 30)
    val employeePosition = varchar("position", 30)
    val employeeExperience = varchar("experience", 30)
    val employeeDescription = varchar("description", 30)
    val employeePassword = varchar("password", 30)

    override val primaryKey = PrimaryKey(employeeId)

    fun insert(employeeDTO: EmployeeDTO) {
        transaction {
            insert {
                it[employeeName] = employeeDTO.name
                it[employeeEmail] = employeeDTO.email
                it[employeePhone] = employeeDTO.phone
                it[employeePosition] = employeeDTO.position
                it[employeeExperience] = employeeDTO.experience
                it[employeeDescription] = employeeDTO.description
                it[employeePassword] = employeeDTO.password
            }
        }
    }

    fun fetchEmployee(emailValue: String): EmployeeDTO? {
        return try {
            transaction {
                Employees.select { employeeEmail eq emailValue }.singleOrNull()?.let { row ->
                    EmployeeDTO(
                        id = row[employeeId],
                        name = row[employeeName],
                        email = row[employeeEmail],
                        phone = row[employeePhone],
                        position = row[employeePosition],
                        experience = row[employeeExperience],
                        description = row[employeeDescription],
                        password = row[employeePassword]
                    )
                }
            }
        } catch (e: Exception) {
            null
        }
    }
}