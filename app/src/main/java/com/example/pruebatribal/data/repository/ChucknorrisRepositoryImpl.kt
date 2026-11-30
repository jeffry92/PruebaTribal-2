package com.example.pruebatribal.data.repository

import com.example.pruebatribal.data.mapper.toDomain
import com.example.pruebatribal.data.remote.datasource.ChucknorrisDataSource
import com.example.pruebatribal.domain.error.ChucknorrisError
import com.example.pruebatribal.domain.model.Chucknorris
import com.example.pruebatribal.domain.repository.ChucknorrisRespository
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class ChucknorrisRepositoryImpl @Inject constructor(
    private val dataSource: ChucknorrisDataSource
) : ChucknorrisRespository {
    override suspend fun getChucknorris(): Result<Chucknorris> =
        try {
            Result.success(dataSource.getChucknorris().toDomain())
        } catch (e: IOException) {
            Result.failure(ChucknorrisError.Network)
        } catch (e: HttpException) {
            Result.failure(ChucknorrisError.Http(e.code()))
        } catch (e: Exception) {
            Result.failure(ChucknorrisError.Unknomn)
        }
}