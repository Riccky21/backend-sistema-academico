package com.empresa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.empresa.entity.DataCatalogo;
import com.empresa.repository.DataCatalogoRepository;

@Service
public class DataCatalogoServiceImpl implements DataCatalogoService {

	@Autowired
    private DataCatalogoRepository repository;

    @Override
    public List<DataCatalogo> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Optional<DataCatalogo> obtenerPorId(Integer id) {
        return repository.findById(id);
    }

    @Override
    public DataCatalogo registrar(DataCatalogo obj) {
        return repository.save(obj);
    }

    @Override
    public DataCatalogo actualizar(DataCatalogo obj) {
        return repository.save(obj);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }

    @Override
    public List<DataCatalogo> buscarPorDescripcion(String descripcion) {
        return repository.findByDescripcionContainingIgnoreCase(descripcion);
    }
}
