package com.example.pruebatribal.data.remote.datasource

import com.example.pruebatribal.data.mapper.ChucknorrisResponseDto
import com.example.pruebatribal.data.remote.ChucknorrisApi
import javax.inject.Inject

class ChucknorrisDataSource @Inject constructor(
    private val api: ChucknorrisApi
) {

    suspend fun getChucknorris(): ChucknorrisResponseDto =
        api.getChucknorris()
}