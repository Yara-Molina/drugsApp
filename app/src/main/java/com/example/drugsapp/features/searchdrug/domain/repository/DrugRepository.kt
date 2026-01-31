package com.example.drugsapp.features.searchdrug.domain.repository

import com.example.drugsapp.features.searchdrug.domain.entities.Drug

interface DrugRepository {
    suspend fun searchDrug(name: String): List<Drug>
}