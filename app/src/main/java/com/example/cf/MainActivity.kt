package com.example.cf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface {
                    // Current Screen State: "Home", "Alerts", "Profile", "ReportLost", "ReportFound"
                    var currentScreen by remember { mutableStateOf("Home") }

                    when (currentScreen) {
                        "Home" -> {
                            LostAndFoundScreen(
                                onProfileClick = { currentScreen = "Profile" },
                                onAlertsClick = { currentScreen = "Alerts" },
                                onReportLostClick = { currentScreen = "ReportLost" },
                                onReportFoundClick = { currentScreen = "ReportFound" }
                            )
                        }
                        "Alerts" -> {
                            NotificationScreen(
                                onHomeClick = { currentScreen = "Home" },
                                onProfileClick = { currentScreen = "Profile" }
                            )
                        }
                        "Profile" -> {
                            ProfileScreen(
                                onHomeClick = { currentScreen = "Home" },
                                onAlertsClick = { currentScreen = "Alerts" }
                            )
                        }
                        "ReportLost" -> {
                            ReportLostItemScreen(
                                onBackClick = { currentScreen = "Home" }
                            )
                        }
                        "ReportFound" -> {
                            ReportFoundItemScreen(
                                onBackClick = { currentScreen = "Home" },
                                onCameraClick = { currentScreen = "Camera" }
                            )
                        }
                        "Camera" -> {
                            CameraScreen(onBackClick = { currentScreen = "Home" })
                        }
                    }
                }
            }
        }
    }
}