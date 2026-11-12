package com.empresa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.empresa.entity.Estudiante;
import com.empresa.repository.EstudianteRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EstudianteServiceImpl implements EstudianteService {

    private final EstudianteRepository estudianteRepository;

    @Override
    public List<Estudiante> listarEstudiantes() {
        return estudianteRepository.findAll();
    }

    @Override
    public Optional<Estudiante> buscarPorId(Integer id) {
        return estudianteRepository.findById(id);
    }

    @Override
    public Estudiante registrarEstudiante(Estudiante estudiante) {
        if (estudiante.getEstado() == null) {
            estudiante.setEstado("1");
        }
        return estudianteRepository.save(estudiante);
    }

    @Override
    public void eliminarEstudiante(Integer id) {
        estudianteRepository.deleteById(id);
    }
}