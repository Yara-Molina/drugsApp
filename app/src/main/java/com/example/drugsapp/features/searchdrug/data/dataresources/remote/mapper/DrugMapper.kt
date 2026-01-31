package com.example.drugsapp.features.searchdrug.data.dataresources.remote.mapper

import DrugResult
import com.example.drugsapp.features.searchdrug.domain.entities.Drug

fun DrugResult.toDomain(): Drug {
    return Drug(
        name = openfda?.brand_name?.firstOrNull() ?: "Desconocido",
        indications = indications_and_usage?.firstOrNull() ?: "No disponible",
        warnings = warnings?.firstOrNull() ?: "No disponible",
        sideEffects = adverse_reactions?.firstOrNull() ?: "No disponible",
        foodRestrictions = food_safety_warning?.firstOrNull() ?: "No disponible"
    )
}
