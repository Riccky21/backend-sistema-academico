package com.empresa.service;

import com.empresa.entity.Seccion;
import java.util.List;
import java.util.Optional;

public interface SeccionService {
    List<Seccion> listarSecciones();
    Optional<Seccion> buscarPorId(Integer id);
    Seccion registrarSeccion(Seccion seccion);
    void eliminarSeccion(Integer id);
}