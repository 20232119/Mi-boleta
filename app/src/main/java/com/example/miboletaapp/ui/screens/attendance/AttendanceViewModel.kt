package com.example.miboletaapp.ui.screens.attendance

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.miboletaapp.data.dto.GradesResponse
import com.example.miboletaapp.data.local.SessionManager
import com.example.miboletaapp.domain.repository.GradesRepository
import com.example.miboletaapp.ui.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException

class AttendanceViewModel(
    private val gradesRepository: GradesRepository,
    val sessionManager: SessionManager
) : ViewModel() {

    private val _attendanceState = MutableStateFlow<UiState<GradesResponse>>(UiState.Loading)
    val attendanceState: StateFlow<UiState<GradesResponse>> = _attendanceState.asStateFlow()

    init {
        fetchAttendance()
    }

    fun fetchAttendance() {
        viewModelScope.launch {
            _attendanceState.value = UiState.Loading
            try {
                val response = gradesRepository.getGrades()
                if (response.isSuccessful) {
                    response.body()?.let {
                        _attendanceState.value = UiState.Success(it)
                    } ?: run {
                        _attendanceState.value = UiState.Error("No se encontraron datos")
                    }
                } else if (response.code() == 401) {
                    _attendanceState.value = UiState.Error("Sesión expirada")
                } else {
                    _attendanceState.value = UiState.Error("Error al cargar asistencias (${response.code()})")
                }
            } catch (e: Exception) {
                val message = if (e is IOException) "Sin conexión a Internet" else (e.message ?: "Error de conexión")
                _attendanceState.value = UiState.Error(message)
            }
        }
    }
}
