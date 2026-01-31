package com.example.drugsapp.features.searchdrug.domain.entities

data class Drug(
    val name: String,
    val indications: String,
    val warnings: String,
    val sideEffects: String,
    val foodRestrictions: String
)
