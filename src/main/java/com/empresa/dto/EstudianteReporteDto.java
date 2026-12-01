package com.empresa.dto;

import java.util.List;

public record EstudianteReporteDto(
        List<EstudianteCantidadDto> porCarrera, List<EstudianteCantidadDto> porEstado) {
}
