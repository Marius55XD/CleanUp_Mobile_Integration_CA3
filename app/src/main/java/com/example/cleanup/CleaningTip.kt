package com.example.cleanup

import kotlinx.serialization.Serializable

@Serializable
data class CleaningTip(
    val id: Int,
    val tip: String
)