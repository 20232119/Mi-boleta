package com.example.miboletaapp.data.repository

import com.example.miboletaapp.data.api.ApiService
import com.example.miboletaapp.data.dto.LoginRequest
import com.example.miboletaapp.data.dto.LoginResponse
import com.example.miboletaapp.data.local.SessionManager
import com.example.miboletaapp.domain.repository.AuthRepository
import retrofit2.Response

class AuthRepositoryImpl(
    private val apiService: ApiService,
    private val sessionManager: SessionManager
) : AuthRepository {
    override suspend fun login(request: LoginRequest): Response<LoginResponse> {
        val response = apiService.login(request)
        if (response.isSuccessful) {
            response.body()?.let {
                sessionManager.saveSession(
                    it.token, 
                    it.user.id ?: "", 
                    it.user.name ?: "", 
                    it.user.username ?: ""
                )
            }
        }
        return response
    }

    override suspend fun logout(): Response<Unit> {
        val response = apiService.logout()
        sessionManager.clearSession()
        return response
    }
}
