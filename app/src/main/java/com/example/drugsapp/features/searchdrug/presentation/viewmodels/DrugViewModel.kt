package com.example.drugsapp.features.searchdrug.presentation.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.drugsapp.features.searchdrug.domain.usecases.SearchDrugUseCase
import com.example.drugsapp.features.searchdrug.presentation.screens.DrugUiState
import kotlinx.coroutines.launch

class DrugViewModel(
    private val searchDrugUseCase: SearchDrugUseCase
) : ViewModel() {

    var uiState by mutableStateOf(DrugUiState())
        private set

    fun searchDrug(name: String) {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)
            try {
                val result = searchDrugUseCase(name)
                uiState = DrugUiState(drugs = result)
            } catch (e: Exception) {
                uiState = DrugUiState(error = "Error al buscar medicamento")
            }
        }
    }
}
