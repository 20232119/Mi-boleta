package com.example.miboletaapp.ui.screens.grades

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

class GradesViewModel(
    private val gradesRepository: GradesRepository,
    val sessionManager: SessionManager
) : ViewModel() {

    private val _gradesState = MutableStateFlow<UiState<GradesResponse>>(UiState.Loading)
    val gradesState: StateFlow<UiState<GradesResponse>> = _gradesState.asStateFlow()

    init {
        fetchGrades()
    }

    fun fetchGrades() {
        viewModelScope.launch {
            _gradesState.value = UiState.Loading
            try {
                val response = gradesRepository.getGrades()
                if (response.isSuccessful) {
                    response.body()?.let {
                        _gradesState.value = UiState.Success(it)
                    } ?: run {
                        _gradesState.value = UiState.Error("No se encontraron datos")
                    }
                } else if (response.code() == 401) {
                    sessionManager.clearSession()
                    _gradesState.value = UiState.Error("Sesión expirada")
                } else {
                    _gradesState.value = UiState.Error("Error al cargar calificaciones (${response.code()})")
                }
            } catch (e: Exception) {
                val message = if (e is IOException) "Sin conexión a Internet" else (e.message ?: "Error de conexión")
                _gradesState.value = UiState.Error(message)
            }
        }
    }
}
