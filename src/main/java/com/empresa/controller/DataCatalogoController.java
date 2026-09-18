package com.empresa.controller;

import com.empresa.entity.DataCatalogo;
import com.empresa.service.DataCatalogoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/url/dataCatalogo")
public class DataCatalogoController {

    @Autowired
    private DataCatalogoService service;

    @GetMapping
    public ResponseEntity<List<DataCatalogo>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DataCatalogo> obtenerPorId(@PathVariable Integer id) {
        return service.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<DataCatalogo> registrar(@RequestBody DataCatalogo obj) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.registrar(obj));
    }

    @PutMapping
    public ResponseEntity<DataCatalogo> actualizar(@RequestBody DataCatalogo obj) {
        return ResponseEntity.ok(service.actualizar(obj));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar/descripcion/{descripcion}")
    public ResponseEntity<List<DataCatalogo>> buscarPorDescripcion(@PathVariable String descripcion) {
        return ResponseEntity.ok(service.buscarPorDescripcion(descripcion));
    }
}
