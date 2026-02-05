package com.example.cf.data

import androidx.compose.ui.graphics.Color

data class LostItem(
    val title: String,
    val location: String,
    val matchPercent: Int,
    val color: Color
)
