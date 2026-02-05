package com.example.cf

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationScreen(
    onHomeClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    Scaffold(
        containerColor = Color.White,
        bottomBar = { BottomNavBarNotification(onHomeClick, onProfileClick) }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = innerPadding.calculateTopPadding() + 24.dp,
                bottom = innerPadding.calculateBottomPadding() + 16.dp,
                start = 16.dp,
                end = 16.dp
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Notifications", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1F1F1F))
                    Text(text = "Mark all read", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1565C0), modifier = Modifier.clickable { })
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = "Stay updated on your items", fontSize = 16.sp, color = Color.Gray)
                Spacer(modifier = Modifier.height(24.dp))
                HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Cards
            item {
                NotificationCard(Icons.Default.Star, Color(0xFFF3E5F5), Color(0xFFAA00FF), "New AI Match Found!", "Your lost backpack has a 94% match in the Library", "5 minutes ago", true)
            }
            item {
                NotificationCard(Icons.Default.AddCircle, Color(0xFFE3F2FD), Color(0xFF1565C0), "3 New Matches Available", "We found similar items to your lost phone", "2 hours ago", true)
            }
            item {
                NotificationCard(Icons.Default.CheckCircle, Color(0xFFE8F5E9), Color(0xFF2E7D32), "Item Claimed Successfully", "Your student ID has been marked as returned", "1 day ago", false)
            }
            item {
                NotificationCard(Icons.Default.Notifications, Color(0xFFE3F2FD), Color(0xFF1565C0), "Location Update", "Found item moved to Lost & Found office", "2 days ago", false)
            }
            item {
                NotificationCard(Icons.Default.Warning, Color(0xFFFFF3E0), Color(0xFFE65100), "Pickup Reminder", "Your claimed item is waiting at Security Office", "2 days ago", false)
            }
        }
    }
}

@Composable
fun NotificationCard(icon: ImageVector, iconBg: Color, iconColor: Color, title: String, subtitle: String, time: String, isUnread: Boolean) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        shape = RoundedCornerShape(16.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFEEEEEE)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
            Box(modifier = Modifier.size(48.dp).background(iconBg, CircleShape), contentAlignment = Alignment.Center) {
                Icon(imageVector = icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(24.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                    Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF1F1F1F), modifier = Modifier.weight(1f))
                    if (isUnread) Box(modifier = Modifier.padding(start = 8.dp, top = 4.dp).size(8.dp).background(Color(0xFF1565C0), CircleShape))
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = subtitle, fontSize = 14.sp, color = Color.Gray, lineHeight = 20.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = time, fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
fun BottomNavBarNotification(onHomeClick: () -> Unit, onProfileClick: () -> Unit) {
    NavigationBar(containerColor = Color.White, tonalElevation = 8.dp) {
        NavigationBarItem(
            icon = { Icon(Icons.Outlined.Home, contentDescription = "Home") },
            label = { Text("Home") },
            selected = false,
            onClick = { onHomeClick() },
            colors = NavigationBarItemDefaults.colors(indicatorColor = Color.Transparent)
        )
        NavigationBarItem(
            icon = { Icon(Icons.Filled.Notifications, contentDescription = "Alerts") },
            label = { Text("Alerts") },
            selected = true,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = Color(0xFF1565C0), selectedTextColor = Color(0xFF1565C0), indicatorColor = Color.Transparent)
        )
        NavigationBarItem(
            icon = { Icon(Icons.Outlined.Person, contentDescription = "Profile") },
            label = { Text("Profile") },
            selected = false,
            onClick = { onProfileClick() },
            colors = NavigationBarItemDefaults.colors(indicatorColor = Color.Transparent)
        )
    }
}