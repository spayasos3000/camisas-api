package com.example.demo.service

import com.example.demo.dto.CategoriaDTO
import com.example.demo.mapper.CategoriaMapper
import com.example.demo.repository.CategoriaRepository
import org.springframework.stereotype.Service

@Service
class CategoriaService(val repo: CategoriaRepository) {
    fun all() = repo.findAll().map(CategoriaMapper::toDto)
    fun get(id: Long) = CategoriaMapper.toDto(repo.findById(id).orElseThrow())
    fun create(dto: CategoriaDTO) = CategoriaMapper.toDto(repo.save(CategoriaMapper.toEntity(dto)))
}
