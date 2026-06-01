package com.mediocreatbest.nope

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.mediocreatbest.nope.ui.screens.HomeScreen
import com.mediocreatbest.nope.ui.theme.NopeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NopeTheme {
                HomeScreen()
            }
        }
    }
}
