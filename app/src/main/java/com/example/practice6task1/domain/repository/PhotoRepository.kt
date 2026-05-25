package com.example.practice6task1.domain.repository

import com.example.practice6task1.domain.model.Photo

interface PhotoRepository {
    suspend fun getPhotos(): List<Photo>
}