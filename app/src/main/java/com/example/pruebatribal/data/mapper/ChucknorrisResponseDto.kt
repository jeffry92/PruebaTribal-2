package com.example.pruebatribal.data.mapper

import com.example.pruebatribal.data.remote.DataChucknorris
import com.example.pruebatribal.domain.model.Chucknorris
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ChucknorrisResponseDto(
    @SerialName("created_at") val createdAt: String? = null,
    @SerialName("value") val value: String? = null
)

fun ChucknorrisResponseDto.toDomain(): Chucknorris = Chucknorris(
    createdAt = createdAt.orEmpty(),
    value = value.orEmpty()
)