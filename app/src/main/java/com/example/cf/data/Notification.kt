package com.example.cf.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class Notification(
    val id: Int,
    val icon: ImageVector,
    val iconBg: Color,
    val iconColor: Color,
    val title: String,
    val subtitle: String,
    val time: String,
    val isUnread: Boolean
)
