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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    onHomeClick: () -> Unit,
    onAlertsClick: () -> Unit
) {
    Scaffold(
        containerColor = Color(0xFFF8F9FA),
        bottomBar = { BottomNavBarProfile(onHomeClick, onAlertsClick) }
    ) { innerPadding ->

        Box(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier.fillMaxWidth().height(200.dp)
                    .background(brush = Brush.horizontalGradient(colors = listOf(Color(0xFF1565C0), Color(0xFF2E7D32))))
            )
            LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = innerPadding) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(top = 48.dp, start = 24.dp, end = 24.dp, bottom = 20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "Profile", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                        Icon(imageVector = Icons.Default.Settings, contentDescription = "Settings", tint = Color.White, modifier = Modifier.size(28.dp).clickable { })
                    }
                }
                item { ProfileInfoCard() }
                item { Spacer(modifier = Modifier.height(24.dp)) }
                item {
                    Column(modifier = Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        ProfileMenuItem(Icons.Default.List, Color(0xFF1565C0), Color(0xFFE3F2FD), "My Items History", "View all reported items")
                        ProfileMenuItem(Icons.Default.Notifications, Color(0xFFAA00FF), Color(0xFFF3E5F5), "Notification Settings", "Manage alerts and updates")
                        ProfileMenuItem(Icons.Default.Lock, Color(0xFF2E7D32), Color(0xFFE8F5E9), "Privacy & Security", "Control your data")
                        ProfileMenuItem(Icons.Default.Info, Color(0xFFE65100), Color(0xFFFFF3E0), "Help & Support", "FAQs and contact us")
                    }
                }
                item {
                    Spacer(modifier = Modifier.height(24.dp))
                    Card(
                        onClick = { },
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).height(56.dp)
                    ) {
                        Row(modifier = Modifier.fillMaxSize(), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.ArrowBack, contentDescription = null, tint = Color(0xFFD32F2F))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "Log Out", color = Color(0xFFD32F2F), fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        }
                    }
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(text = "Version 1.0.0 • Made with ❤ for students", modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center, color = Color.Gray, fontSize = 12.sp)
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }
}

@Composable
fun ProfileInfoCard() {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(24.dp),
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
    ) {
        Column(modifier = Modifier.padding(vertical = 32.dp, horizontal = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(modifier = Modifier.size(80.dp).background(brush = Brush.linearGradient(colors = listOf(Color(0xFF1565C0), Color(0xFF2E7D32))), shape = CircleShape), contentAlignment = Alignment.Center) {
                Text(text = "AS", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Anonymous Student", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "student@campus.edu", fontSize = 14.sp, color = Color.Gray)
            Text(text = "Member since Jan 2026", fontSize = 12.sp, color = Color.Gray.copy(alpha = 0.8f))
            Spacer(modifier = Modifier.height(24.dp))
            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f))
            Spacer(modifier = Modifier.height(24.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                ProfileStat("3", "Items Lost", Color(0xFF1565C0))
                ProfileStat("5", "Items Found", Color(0xFF2E7D32))
                ProfileStat("2", "Reunited", Color(0xFFAA00FF))
            }
        }
    }
}

@Composable
fun ProfileStat(number: String, label: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = number, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = color)
        Text(text = label, fontSize = 12.sp, color = Color.Gray)
    }
}

@Composable
fun ProfileMenuItem(icon: ImageVector, iconColor: Color, iconBg: Color, title: String, subtitle: String) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(modifier = Modifier.padding(16.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(48.dp).background(iconBg, CircleShape), contentAlignment = Alignment.Center) {
                Icon(imageVector = icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(24.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = title, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, color = Color.Black)
                Text(text = subtitle, fontSize = 13.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
fun BottomNavBarProfile(onHomeClick: () -> Unit, onAlertsClick: () -> Unit) {
    NavigationBar(containerColor = Color.White, tonalElevation = 8.dp) {
        NavigationBarItem(
            icon = { Icon(Icons.Outlined.Home, contentDescription = "Home") },
            label = { Text("Home") },
            selected = false,
            onClick = { onHomeClick() },
            colors = NavigationBarItemDefaults.colors(indicatorColor = Color.Transparent)
        )
        NavigationBarItem(
            icon = { Icon(Icons.Outlined.Notifications, contentDescription = "Alerts") },
            label = { Text("Alerts") },
            selected = false,
            onClick = { onAlertsClick() },
            colors = NavigationBarItemDefaults.colors(indicatorColor = Color.Transparent)
        )
        NavigationBarItem(
            icon = { Icon(Icons.Filled.Person, contentDescription = "Profile") },
            label = { Text("Profile") },
            selected = true,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = Color(0xFF1565C0), selectedTextColor = Color(0xFF1565C0), indicatorColor = Color.Transparent)
        )
    }
}