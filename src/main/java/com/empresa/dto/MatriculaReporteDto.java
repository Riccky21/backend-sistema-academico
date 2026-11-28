package com.empresa.dto;

import java.util.List;

public record MatriculaReporteDto(
        List<MatriculaCantidadDto> porEstado,
        List<MatriculaCantidadDto> porPeriodo) {
}
