package com.empresa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.empresa.entity.Curso;


public interface CursoRepository extends JpaRepository<Curso, Integer> {

}