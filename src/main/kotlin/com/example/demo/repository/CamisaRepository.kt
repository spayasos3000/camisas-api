package com.example.demo.repository

import com.example.demo.domain.Camisa
import org.springframework.data.jpa.repository.JpaRepository

interface CamisaRepository: JpaRepository<Camisa, Long>
