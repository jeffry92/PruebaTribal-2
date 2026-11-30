package com.example.pruebatribal.ui.chucknorris

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pruebatribal.domain.error.ChucknorrisError
import com.example.pruebatribal.domain.usecase.GetChucknorrisCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChucknorrisViewModel @Inject constructor(
    private val getChucknorrisCase: GetChucknorrisCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<ChucknorrisUiState>(ChucknorrisUiState.Loading)
    val uiState: StateFlow<ChucknorrisUiState> = _uiState.asStateFlow()

    init {
        loadChucknorris()
    }

    fun loadChucknorris() {
        viewModelScope.launch {
            _uiState.value = ChucknorrisUiState.Loading
            getChucknorrisCase()
                .onSuccess { _uiState.value = ChucknorrisUiState.Success(it) }
                .onFailure { _uiState.value = ChucknorrisUiState.Error(it.toMessage()) }
        }
    }

    private fun Throwable.toMessage(): String = when (this) {
        is ChucknorrisError.Network -> "Sin conexión a internet"
        is ChucknorrisError.Http -> "Error del servidor (${this.code})"
        else -> "Ocurrió un error inesperado"
    }
}