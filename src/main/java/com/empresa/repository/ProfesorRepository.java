package com.empresa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.empresa.entity.Profesor;


public interface ProfesorRepository extends JpaRepository<Profesor, Integer> {
}