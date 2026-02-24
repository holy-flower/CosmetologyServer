package com.example.database.work_schedule

import com.example.database.employee.Employees
import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.select
import org.jetbrains.exposed.sql.transactions.transaction

object WorkSchedules : Table("work_schedules") {
    val workEmployee = long("employee").references(Employees.employeeId)
    val workTimeStart = varchar("time_start", 30)
    val workTimeEnd = varchar("time_end", 30)
    val workMonday = bool("monday")
    val workTuesday = bool("tuesday")
    val workWednesday = bool("wednesday")
    val workThursday = bool("thursday")
    val workFriday = bool("friday")
    val workSaturday = bool("saturday")
    val workSunday = bool("sunday")

    fun insertWorkSchedule(workScheduleDTO: WorkScheduleDTO) {
        transaction {
            val employeeExists = Employees.select { Employees.employeeId eq workScheduleDTO.employee }.any()
            if (!employeeExists) {
                throw IllegalArgumentException("Employee with ID ${workScheduleDTO.employee} does not exists")
            }

            WorkSchedules.insert {
                it[workEmployee] = workScheduleDTO.employee
                it[workTimeStart] = workScheduleDTO.timeStart
                it[workTimeEnd] = workScheduleDTO.timeEnd
                it[workMonday] = workScheduleDTO.monday
                it[workTuesday] = workScheduleDTO.tuesday
                it[workWednesday] = workScheduleDTO.wednesday
                it[workThursday] = workScheduleDTO.thursday
                it[workFriday] = workScheduleDTO.friday
                it[workSaturday] = workScheduleDTO.saturday
                it[workSunday] = workScheduleDTO.sunday
            }
        }
    }
}