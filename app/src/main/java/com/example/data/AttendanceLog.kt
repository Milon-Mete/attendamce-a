package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "attendance_logs")
data class AttendanceLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val employeeId: String,
    val employeeName: String,
    val department: String,
    val timestamp: Long,
    val latitude: Double,
    val longitude: Double,
    val photoPath: String,
    val isSynced: Boolean = false
)
