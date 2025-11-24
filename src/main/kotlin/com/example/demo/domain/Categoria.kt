package com.example.demo.domain

import jakarta.persistence.*

@Entity
data class Categoria(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    val nombre: String
)
