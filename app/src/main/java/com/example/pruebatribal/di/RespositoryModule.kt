package com.example.pruebatribal.di

import com.example.pruebatribal.data.repository.ChucknorrisRepositoryImpl
import com.example.pruebatribal.domain.repository.ChucknorrisRespository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RespositoryModule {

    @Binds
    @Singleton
    abstract fun binChucknorrisRepository(impl: ChucknorrisRepositoryImpl): ChucknorrisRespository
}