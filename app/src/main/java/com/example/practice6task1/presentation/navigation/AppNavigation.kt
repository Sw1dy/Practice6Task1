package com.example.practice6task1.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.practice6task1.domain.model.Photo
import com.example.practice6task1.presentation.photos.PhotosScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.PHOTOS_LIST
    ) {
        composable(Routes.PHOTOS_LIST) {
            PhotosScreen(
                onPhotoClick = { photo: Photo ->
                    // Детальный экран подключим следующим шагом
                }
            )
        }
    }
}