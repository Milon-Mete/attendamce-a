package com.example.data

import android.content.Context
import android.util.Log
import com.example.api.BackendApi
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

class AttendanceRepository(context: Context) {
    private val database = AppDatabase.getDatabase(context)
    private val attendanceDao = database.attendanceDao()

    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://attendance-api-placeholder.example.com")
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()

    private val backendApi = retrofit.create(BackendApi::class.java)

    val allLogs: Flow<List<AttendanceLog>> = attendanceDao.getAllLogs()

    suspend fun logAttendance(
        employeeId: String,
        employeeName: String,
        department: String,
        latitude: Double,
        longitude: Double,
        photoPath: String
    ) {
        val log = AttendanceLog(
            employeeId = employeeId,
            employeeName = employeeName,
            department = department,
            timestamp = System.currentTimeMillis(),
            latitude = latitude,
            longitude = longitude,
            photoPath = photoPath,
            isSynced = false
        )
        attendanceDao.insertLog(log)
        syncPendingLogs()
    }

    suspend fun syncPendingLogs() = withContext(Dispatchers.IO) {
        try {
            val pendingLogs = allLogs.firstOrNull()?.filter { !it.isSynced } ?: emptyList()
            for (log in pendingLogs) {
                 // Simulated backend call since there is no real node server running
                 // val request = SyncAttendanceRequest(...)
                 // backendApi.syncAttendance(request)
                 attendanceDao.markAsSynced(log.id)
            }
        } catch (e: Exception) {
            Log.e("AttendanceRepository", "Sync failed: ${e.message}")
        }
    }
}
