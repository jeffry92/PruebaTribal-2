package com.example.pruebatribal.ui.chucknorris


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ChucknorrisScreen(
    viewModel: ChucknorrisViewModel = hiltViewModel()
) {

    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val textColor = MaterialTheme.colorScheme.onSurface

    Column(modifier = Modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.background)
        .safeDrawingPadding()
        .padding(16.dp)
    ) {
        when (val current = state) {
            is ChucknorrisUiState.Loading -> Text("Cargando...")

            is ChucknorrisUiState.Success -> {
                Text(current.chucknorris.createdAt, color = textColor)
                Text(current.chucknorris.value, color = textColor)
            }

            is ChucknorrisUiState.Error -> Text(current.message)
        }
    }
}