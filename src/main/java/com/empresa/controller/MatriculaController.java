package com.empresa.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.empresa.dto.MatriculaConsultaDto;
import com.empresa.dto.MatriculaReporteDto;
import com.empresa.entity.Matricula;
import com.empresa.service.MatriculaService;

import com.empresa.util.AppSettings;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/matriculas")
@CrossOrigin(AppSettings.URL_CROSS_ORIGIN)
@RequiredArgsConstructor
public class MatriculaController {

    private final  MatriculaService matriculaService;

    @GetMapping
    public ResponseEntity<List<Matricula>> listar() {
        return ResponseEntity.ok(matriculaService.listarMatriculas());
    }

    @GetMapping("/consulta")
    public ResponseEntity<List<MatriculaConsultaDto>> consultar(
            @RequestParam(required = false) Integer idEstudiante,
            @RequestParam(required = false) Integer idEstadoMatricula) {
        if ((idEstudiante == null && idEstadoMatricula == null)
                || (idEstudiante != null && idEstudiante <= 0)
                || (idEstadoMatricula != null && idEstadoMatricula <= 0)) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(matriculaService.consultar(idEstudiante, idEstadoMatricula));
    }

    @GetMapping("/reporte")
    public ResponseEntity<MatriculaReporteDto> reporte() {
        return ResponseEntity.ok(matriculaService.generarReporte());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Matricula> buscarPorId(@PathVariable Integer id) {
        return matriculaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Matricula> registrar(@RequestBody Matricula matricula) {
        Matricula nuevaMatricula = matriculaService.registrarMatricula(matricula);
        return ResponseEntity.ok(nuevaMatricula);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Matricula> actualizar(@PathVariable Integer id, @RequestBody Matricula matricula) {
        if (!matriculaService.buscarPorId(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        matricula.setIdMatricula(id);
        Matricula matriculaActualizada = matriculaService.registrarMatricula(matricula);
        return ResponseEntity.ok(matriculaActualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (!matriculaService.buscarPorId(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        matriculaService.eliminarMatricula(id);
        return ResponseEntity.ok().build();
    }
}