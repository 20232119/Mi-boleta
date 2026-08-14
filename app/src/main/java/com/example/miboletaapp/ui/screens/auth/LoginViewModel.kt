package com.example.miboletaapp.ui.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.miboletaapp.data.dto.LoginRequest
import com.example.miboletaapp.data.dto.LoginResponse
import com.example.miboletaapp.domain.repository.AuthRepository
import com.example.miboletaapp.ui.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.IOException

class LoginViewModel(private val repository: AuthRepository) : ViewModel() {
    private val _loginState = MutableStateFlow<UiState<LoginResponse>>(UiState.Idle)
    val loginState: StateFlow<UiState<LoginResponse>> = _loginState

    fun login(username: String, password: String) {
        val trimmedUser = username.trim()
        val trimmedPass = password.trim()
        
        if (trimmedUser.isEmpty() || trimmedPass.isEmpty()) {
            _loginState.value = UiState.Error("Matrícula y contraseña son obligatorias")
            return
        }

        viewModelScope.launch {
            _loginState.value = UiState.Loading
            try {
                val response = repository.login(LoginRequest(trimmedUser, trimmedPass))
                if (response.isSuccessful) {
                    response.body()?.let {
                        _loginState.value = UiState.Success(it)
                    } ?: run {
                        _loginState.value = UiState.Error("Respuesta vacía del servidor")
                    }
                } else {
                    when (response.code()) {
                        401 -> _loginState.value = UiState.Error("Matrícula o contraseña incorrectas")
                        403 -> _loginState.value = UiState.Error("Esta cuenta no es de estudiante")
                        else -> _loginState.value = UiState.Error("Error del servidor (${response.code()})")
                    }
                }
            } catch (e: Exception) {
                val message = if (e is IOException) "Sin conexión a Internet" else (e.message ?: "Error desconocido")
                _loginState.value = UiState.Error(message)
            }
        }
    }

    fun resetState() {
        _loginState.value = UiState.Idle
    }

    fun logout(onComplete: () -> Unit) {
        viewModelScope.launch {
            try {
                repository.logout()
            } catch (e: Exception) {
                // Ignore logout error
            } finally {
                onComplete()
            }
        }
    }
}
