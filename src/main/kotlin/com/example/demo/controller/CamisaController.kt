package com.example.demo.controller

import com.example.demo.dto.CamisaDTO
import com.example.demo.service.CamisaService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/camisas")
class CamisaController(val service: CamisaService) {

    @GetMapping fun all() = service.all()
    @GetMapping("/{id}") fun get(@PathVariable id: Long) = service.get(id)
    @PostMapping fun create(@RequestBody dto: CamisaDTO) = service.create(dto)
    @DeleteMapping("/{id}") fun delete(@PathVariable id: Long) = service.delete(id)
}
