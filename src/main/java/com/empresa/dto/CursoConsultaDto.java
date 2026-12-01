package com.empresa.dto;

public record CursoConsultaDto(
        Integer idCurso, String codigoCurso, String nombre, String nivel,
        String areaCurso, Integer creditos, String estado) {
}
