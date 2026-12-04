package com.example.praktikum10.viewmodel

@file:OptIn(InternalSerializationApi::class)



import com.example.praktikum10.modeldata.DataSiswa

import kotlinx.serialization.InternalSerializationApi


sealed interface StatusUIDetail {
    data class Success(val satusiswa: DataSiswa) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}

