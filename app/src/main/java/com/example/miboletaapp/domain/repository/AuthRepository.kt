package com.example.miboletaapp.domain.repository

import com.example.miboletaapp.data.dto.LoginRequest
import com.example.miboletaapp.data.dto.LoginResponse
import retrofit2.Response

interface AuthRepository {
    suspend fun login(request: LoginRequest): Response<LoginResponse>
    suspend fun logout(): Response<Unit>
}
