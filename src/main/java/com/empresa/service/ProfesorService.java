package com.empresa.service;

import com.empresa.entity.Profesor;
import java.util.List;
import java.util.Optional;

public interface ProfesorService {
    List<Profesor> listarProfesores();
    Optional<Profesor> buscarPorId(Integer id);
    Profesor registrarProfesor(Profesor profesor);
    void eliminarProfesor(Integer id);
}