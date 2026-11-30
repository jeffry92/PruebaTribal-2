package com.example.pruebatribal.domain.usecase

import com.example.pruebatribal.domain.model.Chucknorris
import com.example.pruebatribal.domain.repository.ChucknorrisRespository
import javax.inject.Inject

class GetChucknorrisCase @Inject constructor(
    private val repository: ChucknorrisRespository
) {
    suspend operator fun invoke(): Result<Chucknorris> = repository.getChucknorris()
}