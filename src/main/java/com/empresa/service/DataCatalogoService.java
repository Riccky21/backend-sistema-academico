package com.empresa.service;

import com.empresa.entity.DataCatalogo;
import java.util.List;
import java.util.Optional;

public interface DataCatalogoService {
    List<DataCatalogo> listarTodos();
    Optional<DataCatalogo> obtenerPorId(Integer id);
    DataCatalogo registrar(DataCatalogo obj);
    DataCatalogo actualizar(DataCatalogo obj);
    void eliminar(Integer id);
    List<DataCatalogo> buscarPorDescripcion(String descripcion);
}
