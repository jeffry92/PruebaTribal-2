package com.example.pruebatribal.ui.chucknorris

import com.example.pruebatribal.domain.model.Chucknorris

sealed interface ChucknorrisUiState {
    data object Loading : ChucknorrisUiState
    data class Success(val chucknorris: Chucknorris) : ChucknorrisUiState
    data class  Error(val message: String) : ChucknorrisUiState
}