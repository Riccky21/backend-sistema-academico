package com.empresa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.empresa.entity.Estudiante;


public interface EstudianteRepository extends JpaRepository<Estudiante, Integer> {
}