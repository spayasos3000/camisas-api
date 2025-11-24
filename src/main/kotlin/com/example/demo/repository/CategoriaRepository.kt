package com.example.demo.repository

import com.example.demo.domain.Categoria
import org.springframework.data.jpa.repository.JpaRepository

interface CategoriaRepository: JpaRepository<Categoria, Long>
