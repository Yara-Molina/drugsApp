package com.example.drugsapp.core.di

import DrugRepositoryImpl
import com.example.drugsapp.core.network.OpenFdaApi
import com.example.drugsapp.features.searchdrug.domain.repository.DrugRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer {

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://api.fda.gov/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val openFdaApi : OpenFdaApi =
        retrofit.create(OpenFdaApi::class.java)

    val drugRepository: DrugRepository =
        DrugRepositoryImpl(openFdaApi)

}