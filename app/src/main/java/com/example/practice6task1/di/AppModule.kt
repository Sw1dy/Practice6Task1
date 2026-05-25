package com.example.practice6task1.di

import com.example.practice6task1.data.remote.PicsumApi
import com.example.practice6task1.data.repository.PhotoRepositoryImpl
import com.example.practice6task1.domain.repository.PhotoRepository
import com.example.practice6task1.domain.usecase.GetPhotosUseCase
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

object AppModule {

    private const val BASE_URL = "https://picsum.photos/"

    private val loggingInterceptor: HttpLoggingInterceptor =
        HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

    private val okHttpClient: OkHttpClient =
        OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()

    private val moshi: Moshi =
        Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()

    private val retrofit: Retrofit =
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()

    private val picsumApi: PicsumApi =
        retrofit.create(PicsumApi::class.java)

    private val photoRepository: PhotoRepository =
        PhotoRepositoryImpl(picsumApi)

    val getPhotosUseCase: GetPhotosUseCase =
        GetPhotosUseCase(photoRepository)
}