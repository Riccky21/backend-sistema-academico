package com.empresa.dto;

import java.util.List;

public record CursoReporteDto(List<CursoCantidadDto> porNivel, List<CursoCantidadDto> porArea) {
}
