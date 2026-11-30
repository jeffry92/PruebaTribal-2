package com.example.pruebatribal.domain.repository

import com.example.pruebatribal.domain.model.Chucknorris

interface ChucknorrisRespository {

    suspend fun getChucknorris(): Result<Chucknorris>
}