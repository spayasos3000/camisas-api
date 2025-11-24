package com.example.demo.dto

data class CamisaDTO(
    val id: Long?,
    val nombre: String,
    val talla: String,
    val precio: Double,
    val categoriaId: Long
)
