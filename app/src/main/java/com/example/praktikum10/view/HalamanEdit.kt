package com.example.praktikum10.view


import androidx.compose.material3.ExperimentalMaterial3Api

import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier

import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.praktikum10.viewmodel.EditViewModel
import com.example.praktikum10.viewmodel.PenyediaViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditSiswaScreen(
    navigateBack: () -> Unit,
    onNavigateUp: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EditViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {

}