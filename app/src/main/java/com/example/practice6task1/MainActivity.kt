package com.example.practice6task1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.practice6task1.presentation.navigation.AppNavigation
import com.example.practice6task1.ui.theme.Practice6Task1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Practice6Task1Theme {
                AppNavigation()
            }
        }
    }
}