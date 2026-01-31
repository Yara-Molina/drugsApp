package com.example.drugsapp.features.searchdrug.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.drugsapp.features.searchdrug.presentation.components.DrugResultCard
import com.example.drugsapp.features.searchdrug.presentation.components.SearchDrugCard
import com.example.drugsapp.features.searchdrug.presentation.viewmodels.DrugViewModel
import com.example.drugsapp.features.searchdrug.presentation.viewmodels.DrugViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchDrugScreen(factory: DrugViewModelFactory) {
    val viewModel: DrugViewModel = viewModel(factory = factory)
    val state = viewModel.uiState
    var query by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Buscar Medicamentos") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            SearchDrugCard(
                query = query,
                onQueryChange = { query = it },
                onSearchClick = { viewModel.searchDrug(query) }
            )

            Spacer(modifier = Modifier.height(16.dp))

            when {
                state.isLoading -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
                state.drugs.isEmpty() -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            text = "Busca un medicamento para ver información",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
                else -> {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.padding(top = 16.dp)
                    ) {
                        items(state.drugs) { drug ->
                            DrugResultCard(drug = drug)
                        }
                    }

                }
                    }
                }
            }
        }

