package com.example.demo.domain

import jakarta.persistence.*

@Entity
data class Camisa(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    val nombre: String,
    val talla: String,
    val precio: Double,

    @ManyToOne @JoinColumn(name="categoria_id")
    val categoria: Categoria
)
