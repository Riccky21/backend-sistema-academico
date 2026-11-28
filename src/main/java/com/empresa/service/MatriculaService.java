package com.empresa.service;

import com.empresa.dto.MatriculaConsultaDto;
import com.empresa.dto.MatriculaReporteDto;
import com.empresa.entity.Matricula;
import java.util.List;
import java.util.Optional;

public interface MatriculaService {
    List<Matricula> listarMatriculas();
    List<MatriculaConsultaDto> consultar(Integer idEstudiante, Integer idEstadoMatricula);
    MatriculaReporteDto generarReporte();
    Optional<Matricula> buscarPorId(Integer id);
    Matricula registrarMatricula(Matricula matricula);
    void eliminarMatricula(Integer id);
}