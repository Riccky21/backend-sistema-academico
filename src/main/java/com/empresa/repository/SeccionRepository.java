package com.empresa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.empresa.entity.Seccion;


public interface SeccionRepository extends JpaRepository<Seccion, Integer> {
}