package com.example.miboletaapp.data.repository

import com.example.miboletaapp.data.api.ApiService
import com.example.miboletaapp.data.dto.GradesResponse
import com.example.miboletaapp.domain.repository.GradesRepository
import retrofit2.Response

class GradesRepositoryImpl(private val apiService: ApiService) : GradesRepository {
    override suspend fun getGrades(): Response<GradesResponse> {
        val response = apiService.getGrades()
        
        if (response.isSuccessful) {
            response.body()?.let { body ->
                val lessonsMap = body.lessons?.associateBy { it.id } ?: emptyMap()
                
                val mappedAttendances = body.attendances?.map { attendance ->
                    val matchingLesson = lessonsMap[attendance.lessonId]
                    attendance.copy(
                        lesson = attendance.lesson ?: matchingLesson
                    )
                }
                
                val enrichedResponse = body.copy(attendances = mappedAttendances)
                return Response.success(enrichedResponse)
            }
        }
        return response
    }
}
