package com.empresa.service;

import com.empresa.dto.EstudianteConsultaDto;
import com.empresa.dto.EstudianteReporteDto;
import com.empresa.entity.Estudiante;
import java.util.List;
import java.util.Optional;

public interface EstudianteService {
    List<Estudiante> listarEstudiantes();
    List<EstudianteConsultaDto> consultar(Integer idCarrera, String estado);
    EstudianteReporteDto generarReporte();
    Optional<Estudiante> buscarPorId(Integer id);
    Estudiante registrarEstudiante(Estudiante estudiante);
    void eliminarEstudiante(Integer id);
}