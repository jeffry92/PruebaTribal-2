package com.example.pruebatribal.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class DataChucknorris(val createdAt : String, val value : String)
