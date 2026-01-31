package com.example.drugsapp.features.searchdrug.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.drugsapp.features.searchdrug.domain.usecases.SearchDrugUseCase

class DrugViewModelFactory(
    private val searchDrugUseCase: SearchDrugUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DrugViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DrugViewModel(searchDrugUseCase) as T
        }
        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}
