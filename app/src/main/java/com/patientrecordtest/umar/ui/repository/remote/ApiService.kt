package com.patientrecordtest.umar.ui.repository.remote

import com.patientrecordtest.umar.commonModel.PatientPost
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("/posts")
    suspend fun postPatient(@Body data: PatientPost): Response<PatientPost>
}