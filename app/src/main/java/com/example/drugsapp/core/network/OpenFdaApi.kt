package com.example.drugsapp.core.network

import DrugResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface OpenFdaApi {
    @GET("drug/label.json")
    suspend fun searchDrug(
        @Query("search") query: String
    ): DrugResponse
}

