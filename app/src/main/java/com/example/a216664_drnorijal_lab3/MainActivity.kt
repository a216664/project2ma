package com.example.a216664_drnorijal_lab3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.a216664_drnorijal_lab3.ui.screens.ShareBitesAppRoot
import com.example.a216664_drnorijal_lab3.ui.theme.ShareBitesTheme

/**
 * Main Entry Point for ShareBites - Community Food Waste Reduction App
 * Matrix: A216664 | Student: Muhammad Diniy Bin Zamani | Lecturer: Dr. Norijal
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ShareBitesTheme {
                ShareBitesAppRoot()
            }
        }
    }
}
