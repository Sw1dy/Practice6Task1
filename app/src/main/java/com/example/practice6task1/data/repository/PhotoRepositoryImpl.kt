package com.example.practice6task1.data.repository

import com.example.practice6task1.data.remote.PicsumApi
import com.example.practice6task1.data.remote.toDomain
import com.example.practice6task1.domain.model.Photo
import com.example.practice6task1.domain.repository.PhotoRepository

class PhotoRepositoryImpl(
    private val api: PicsumApi
) : PhotoRepository {

    override suspend fun getPhotos(): List<Photo> {
        return api.getPhotos().map { photoDto ->
            photoDto.toDomain()
        }
    }
}