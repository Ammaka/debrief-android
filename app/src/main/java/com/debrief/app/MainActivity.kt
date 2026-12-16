package com.debrief.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.debrief.app.presentation.ThemeDemo
import com.debrief.app.ui.theme.DeBriefTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            DeBriefTheme {
                ThemeDemo()
            }
        }
    }
}
