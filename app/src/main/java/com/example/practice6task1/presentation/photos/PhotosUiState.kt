package com.example.practice6task1.presentation.photos

import com.example.practice6task1.domain.model.Photo

sealed interface PhotosUiState {
    data object Loading : PhotosUiState

    data class Success(
        val photos: List<Photo>
    ) : PhotosUiState

    data class Error(
        val message: String
    ) : PhotosUiState
}