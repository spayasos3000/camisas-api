package com.example.demo.mapper

import com.example.demo.domain.Camisa
import com.example.demo.domain.Categoria
import com.example.demo.dto.CamisaDTO

object CamisaMapper {
    fun toDto(c: Camisa) = CamisaDTO(c.id, c.nombre, c.talla, c.precio, c.categoria.id!!)
    fun toEntity(dto: CamisaDTO, categoria: Categoria) =
        Camisa(nombre = dto.nombre, talla = dto.talla, precio = dto.precio, categoria = categoria)
}
