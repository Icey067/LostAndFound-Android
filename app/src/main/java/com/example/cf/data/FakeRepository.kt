package com.example.cf.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.Color

object FakeRepository {

    fun getRecentMatches(): List<LostItem> {
        return listOf(
            LostItem("Black Backpack", "Library", 92, Color.Black),
            LostItem("Student ID", "Cafeteria", 87, Color.Gray),
            LostItem("Wireless Earbuds", "Gym", 85, Color.DarkGray)
        )
    }

    fun getCampusStats(): CampusStats {
        return CampusStats(
            itemsFound = "127",
            itemsReunited = "89",
            activeItems = "38"
        )
    }

    fun getNotifications(): List<Notification> {
        return listOf(
            Notification(
                id = 1,
                icon = Icons.Default.Star,
                iconBg = Color(0xFFF3E5F5),
                iconColor = Color(0xFFAA00FF),
                title = "New AI Match Found!",
                subtitle = "Your lost backpack has a 94% match in the Library",
                time = "5 minutes ago",
                isUnread = true
            ),
            Notification(
                id = 2,
                icon = Icons.Default.AddCircle,
                iconBg = Color(0xFFE3F2FD),
                iconColor = Color(0xFF1565C0),
                title = "3 New Matches Available",
                subtitle = "We found similar items to your lost phone",
                time = "2 hours ago",
                isUnread = true
            ),
            Notification(
                id = 3,
                icon = Icons.Default.CheckCircle,
                iconBg = Color(0xFFE8F5E9),
                iconColor = Color(0xFF2E7D32),
                title = "Item Claimed Successfully",
                subtitle = "Your student ID has been marked as returned",
                time = "1 day ago",
                isUnread = false
            ),
            Notification(
                id = 4,
                icon = Icons.Default.Notifications,
                iconBg = Color(0xFFE3F2FD),
                iconColor = Color(0xFF1565C0),
                title = "Location Update",
                subtitle = "Found item moved to Lost & Found office",
                time = "2 days ago",
                isUnread = false
            ),
            Notification(
                id = 5,
                icon = Icons.Default.Warning,
                iconBg = Color(0xFFFFF3E0),
                iconColor = Color(0xFFE65100),
                title = "Pickup Reminder",
                subtitle = "Your claimed item is waiting at Security Office",
                time = "2 days ago",
                isUnread = false
            )
        )
    }

    fun getUserProfile(): UserProfile {
        return UserProfile(
            initials = "AS",
            name = "Anonymous Student",
            email = "student@campus.edu",
            joinDate = "Member since Jan 2026",
            itemsLost = 3,
            itemsFound = 5,
            itemsReunited = 2
        )
    }
}
