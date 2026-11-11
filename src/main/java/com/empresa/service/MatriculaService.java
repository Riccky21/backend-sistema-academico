package com.empresa.service;

import com.empresa.entity.Matricula;
import java.util.List;
import java.util.Optional;

public interface MatriculaService {
    List<Matricula> listarMatriculas();
    Optional<Matricula> buscarPorId(Integer id);
    Matricula registrarMatricula(Matricula matricula);
    void eliminarMatricula(Integer id);
}