package com.example.miboletaapp.domain.repository

import com.example.miboletaapp.data.dto.GradesResponse
import retrofit2.Response

interface GradesRepository {
    suspend fun getGrades(): Response<GradesResponse>
}
