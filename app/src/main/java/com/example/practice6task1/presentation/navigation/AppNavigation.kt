package com.example.practice6task1.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.practice6task1.presentation.detail.PhotoDetailScreen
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
                onPhotoClick = { photo ->
                    SelectedPhotoHolder.selectedPhoto = photo
                    navController.navigate(Routes.PHOTO_DETAIL)
                }
            )
        }

        composable(Routes.PHOTO_DETAIL) {
            val photo = SelectedPhotoHolder.selectedPhoto

            if (photo != null) {
                PhotoDetailScreen(
                    photo = photo,
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}