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

import com.empresa.dto.CursoConsultaDto;
import com.empresa.dto.CursoReporteDto;
import com.empresa.entity.Curso;
import com.empresa.service.CursoService;

import com.empresa.util.AppSettings;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cursos")
@CrossOrigin(AppSettings.URL_CROSS_ORIGIN)
@RequiredArgsConstructor
public class CursoController {

    
    private final CursoService cursoService;

    @GetMapping
    public ResponseEntity<List<Curso>> listar() {
        return ResponseEntity.ok(cursoService.listarCursos());
    }

    @GetMapping("/consulta")
    public ResponseEntity<List<CursoConsultaDto>> consultar(
            @RequestParam(required = false) Integer idNivel,
            @RequestParam(required = false) Integer idAreaCurso) {
        if ((idNivel == null && idAreaCurso == null)
                || (idNivel != null && idNivel <= 0)
                || (idAreaCurso != null && idAreaCurso <= 0)) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(cursoService.consultar(idNivel, idAreaCurso));
    }

    @GetMapping("/reporte")
    public ResponseEntity<CursoReporteDto> reporte() {
        return ResponseEntity.ok(cursoService.generarReporte());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Curso> buscarPorId(@PathVariable Integer id) {
        return cursoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Curso> registrar(@RequestBody Curso curso) {
        Curso nuevoCurso = cursoService.registrarCurso(curso);
        return ResponseEntity.ok(nuevoCurso);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Curso> actualizar(@PathVariable Integer id, @RequestBody Curso curso) {
        if (!cursoService.buscarPorId(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        curso.setIdCurso(id); // Asumiendo que el campo ID se llama id
        Curso cursoActualizado = cursoService.registrarCurso(curso);
        return ResponseEntity.ok(cursoActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (!cursoService.buscarPorId(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        cursoService.eliminarCurso(id);
        return ResponseEntity.ok().build();
    }
}