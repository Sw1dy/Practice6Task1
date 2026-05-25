package com.example.practice6task1.domain.usecase

import com.example.practice6task1.domain.model.Photo
import com.example.practice6task1.domain.repository.PhotoRepository

class GetPhotosUseCase(
    private val repository: PhotoRepository
) {
    suspend operator fun invoke(): List<Photo> {
        return repository.getPhotos()
    }
}