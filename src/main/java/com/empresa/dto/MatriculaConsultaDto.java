package com.empresa.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record MatriculaConsultaDto(
        Integer idMatricula, String codigoEstudiante, String nombreEstudiante,
        String curso, String aula, String periodo, String estado,
        LocalDateTime fechaMatricula, BigDecimal montoPago) {
}
