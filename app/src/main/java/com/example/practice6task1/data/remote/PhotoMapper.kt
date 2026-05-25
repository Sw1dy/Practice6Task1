package com.example.practice6task1.data.remote

import com.example.practice6task1.domain.model.Photo

fun PhotoDto.toDomain(): Photo {
    return Photo(
        id = id,
        author = author,
        width = width,
        height = height,
        url = url,
        downloadUrl = downloadUrl
    )
}