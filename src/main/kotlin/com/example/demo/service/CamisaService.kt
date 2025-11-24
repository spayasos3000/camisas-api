package com.example.demo.service

import com.example.demo.dto.CamisaDTO
import com.example.demo.mapper.CamisaMapper
import com.example.demo.repository.CamisaRepository
import com.example.demo.repository.CategoriaRepository
import org.springframework.stereotype.Service

@Service
class CamisaService(
    val repo: CamisaRepository,
    val categoriaRepo: CategoriaRepository
) {
    fun all() = repo.findAll().map(CamisaMapper::toDto)
    fun get(id: Long) = CamisaMapper.toDto(repo.findById(id).orElseThrow())
    fun create(dto: CamisaDTO): CamisaDTO {
        val categoria = categoriaRepo.findById(dto.categoriaId).orElseThrow()
        return CamisaMapper.toDto(repo.save(CamisaMapper.toEntity(dto, categoria)))
    }
    fun delete(id: Long) = repo.deleteById(id)
}
