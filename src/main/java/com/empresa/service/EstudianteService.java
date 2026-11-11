package com.empresa.service;

import com.empresa.entity.Estudiante;
import java.util.List;
import java.util.Optional;

public interface EstudianteService {
    List<Estudiante> listarEstudiantes();
    Optional<Estudiante> buscarPorId(Integer id);
    Estudiante registrarEstudiante(Estudiante estudiante);
    void eliminarEstudiante(Integer id);
}