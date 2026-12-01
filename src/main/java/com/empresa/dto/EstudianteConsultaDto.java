package com.empresa.dto;

public record EstudianteConsultaDto(
        Integer idEstudiante, String codigoEstudiante, String nombreEstudiante,
        String carrera, String estado) {
}
