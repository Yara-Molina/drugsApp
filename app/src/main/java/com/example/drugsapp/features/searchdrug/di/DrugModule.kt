package com.example.drugsapp.features.searchdrug.di

import com.example.drugsapp.core.di.AppContainer
import com.example.drugsapp.features.searchdrug.domain.usecases.SearchDrugUseCase
import com.example.drugsapp.features.searchdrug.presentation.viewmodels.DrugViewModelFactory

class DrugModule(
    private val appContainer: AppContainer
) {

    private fun provideSearchDrugUseCase(): SearchDrugUseCase {
        return SearchDrugUseCase(appContainer.drugRepository)
    }

    fun provideDrugViewModelFactory(): DrugViewModelFactory {
        return DrugViewModelFactory(
            searchDrugUseCase = provideSearchDrugUseCase()
        )
    }

    companion object
}
