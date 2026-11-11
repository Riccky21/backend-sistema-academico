package com.empresa.service;

import com.empresa.entity.Curso;
import java.util.List;
import java.util.Optional;

public interface CursoService {
    List<Curso> listarCursos();
    Optional<Curso> buscarPorId(Integer id);
    Curso registrarCurso(Curso curso);
    void eliminarCurso(Integer id);
}