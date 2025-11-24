package com.example.demo.controller

import com.example.demo.dto.CategoriaDTO
import com.example.demo.service.CategoriaService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/categorias")
class CategoriaController(val service: CategoriaService) {

    @GetMapping fun all() = service.all()
    @GetMapping("/{id}") fun get(@PathVariable id: Long) = service.get(id)
    @PostMapping fun create(@RequestBody dto: CategoriaDTO) = service.create(dto)
}
