package com.example.pruebatribal.data.remote

import com.example.pruebatribal.data.mapper.ChucknorrisResponseDto
import retrofit2.http.GET

interface ChucknorrisApi {

    @GET("jokes/random")
    suspend fun getChucknorris(): ChucknorrisResponseDto
}