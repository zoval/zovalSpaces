package com.project.zovalspaces.launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.project.zovalspaces.feature.home.HomeScreen
import com.project.zovalspaces.ui.theme.ZovalSpacesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ZovalSpacesTheme {
                HomeScreen()
            }
        }
    }
}
