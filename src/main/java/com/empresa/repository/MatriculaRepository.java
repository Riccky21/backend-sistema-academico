package com.empresa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.empresa.entity.Matricula;


public interface MatriculaRepository extends JpaRepository<Matricula, Integer> {
}