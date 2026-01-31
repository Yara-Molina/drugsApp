package com.example.drugsapp.features.searchdrug.domain.usecases

import com.example.drugsapp.features.searchdrug.domain.entities.Drug
import com.example.drugsapp.features.searchdrug.domain.repository.DrugRepository

class SearchDrugUseCase(
    private val repository: DrugRepository
) {
    suspend operator fun invoke(name: String): List<Drug> {
        return repository.searchDrug(name)
    }
}
