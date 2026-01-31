package com.example.drugsapp.features.searchdrug.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.drugsapp.features.searchdrug.domain.entities.Drug

@Composable
fun DrugResultCard(
    drug: Drug,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = drug.name,
                fontWeight = FontWeight.Bold
            )

            Text(text = "Indicaciones: ${drug.indications}")
            Text(text = "Efectos secundarios: ${drug.sideEffects}")
            Text(text = "Restricciones alimentarias: ${drug.foodRestrictions}")
        }
    }
}
