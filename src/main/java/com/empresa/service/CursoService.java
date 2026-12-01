package com.empresa.service;

import com.empresa.dto.CursoConsultaDto;
import com.empresa.dto.CursoReporteDto;
import com.empresa.entity.Curso;
import java.util.List;
import java.util.Optional;

public interface CursoService {
    List<Curso> listarCursos();
    List<CursoConsultaDto> consultar(Integer idNivel, Integer idAreaCurso);
    CursoReporteDto generarReporte();
    Optional<Curso> buscarPorId(Integer id);
    Curso registrarCurso(Curso curso);
    void eliminarCurso(Integer id);
}