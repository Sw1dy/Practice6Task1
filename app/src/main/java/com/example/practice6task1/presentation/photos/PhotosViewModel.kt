package com.example.practice6task1.presentation.photos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practice6task1.di.AppModule
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PhotosViewModel : ViewModel() {

    private val getPhotosUseCase = AppModule.getPhotosUseCase

    private val _uiState = MutableStateFlow<PhotosUiState>(PhotosUiState.Loading)
    val uiState: StateFlow<PhotosUiState> = _uiState.asStateFlow()

    init {
        loadPhotos()
    }

    fun loadPhotos() {
        viewModelScope.launch {
            _uiState.value = PhotosUiState.Loading

            try {
                val photos = getPhotosUseCase()
                _uiState.value = PhotosUiState.Success(photos)
            } catch (e: Exception) {
                _uiState.value = PhotosUiState.Error(
                    message = e.message ?: "Не удалось загрузить фотографии"
                )
            }
        }
    }
}