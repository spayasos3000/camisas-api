package com.example.demo.mapper

import com.example.demo.domain.Categoria
import com.example.demo.dto.CategoriaDTO

object CategoriaMapper {
    fun toDto(c: Categoria) = CategoriaDTO(c.id, c.nombre)
    fun toEntity(dto: CategoriaDTO) = Categoria(nombre = dto.nombre)
}
