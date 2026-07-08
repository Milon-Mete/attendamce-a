package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AttendanceLog
import com.example.data.AttendanceRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AttendanceViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = AttendanceRepository(application)

    val logs: StateFlow<List<AttendanceLog>> = repository.allLogs.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun logAttendance(
        employeeId: String,
        employeeName: String,
        department: String,
        latitude: Double,
        longitude: Double,
        photoPath: String
    ) {
        viewModelScope.launch {
            repository.logAttendance(employeeId, employeeName, department, latitude, longitude, photoPath)
        }
    }

    fun syncData() {
        viewModelScope.launch {
            repository.syncPendingLogs()
        }
    }
}
