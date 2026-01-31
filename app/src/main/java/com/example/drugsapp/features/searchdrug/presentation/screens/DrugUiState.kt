package com.example.drugsapp.features.searchdrug.presentation.screens

import com.example.drugsapp.features.searchdrug.domain.entities.Drug

data class DrugUiState(
    val isLoading: Boolean = false,
    val drugs: List<Drug> = emptyList(),
    val error: String? = null
)
