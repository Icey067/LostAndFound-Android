package com.example.cf  // Make sure this matches your project's package name!

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.example.cf.ui.theme.CampusFindTheme // Use your actual Theme import if different, or delete this line if it turns red

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // This wrapper applies your app's colors/fonts
            // If "CampusFindTheme" is red/unresolved, you can remove it and just keep Surface
            MaterialTheme {
                Surface {
                    // CALL YOUR NEW SCREEN HERE
                    LostAndFoundScreen()
                }
            }
        }
    }
}