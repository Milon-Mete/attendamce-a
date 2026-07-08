package com.example.api

import com.squareup.moshi.JsonClass
import retrofit2.http.Body
import retrofit2.http.POST

@JsonClass(generateAdapter = true)
data class SyncAttendanceRequest(
    val employeeId: String,
    val employeeName: String,
    val department: String,
    val timestamp: Long,
    val latitude: Double,
    val longitude: Double,
    val photoBase64: String
)

@JsonClass(generateAdapter = true)
data class SyncResponse(
    val success: Boolean,
    val message: String
)

interface BackendApi {
    @POST("/api/attendance")
    suspend fun syncAttendance(@Body request: SyncAttendanceRequest): SyncResponse
}
