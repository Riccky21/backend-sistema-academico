package com.empresa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import com.empresa.dto.EstudianteConsultaDto;
import com.empresa.dto.EstudianteReporteDto;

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
    public List<EstudianteConsultaDto> consultar(Integer idCarrera, String estado) {
        return estudianteRepository.consultar(idCarrera, estado);
    }

    @Override
    @Transactional(readOnly = true, isolation = Isolation.REPEATABLE_READ)
    public EstudianteReporteDto generarReporte() {
        return new EstudianteReporteDto(estudianteRepository.contarPorCarrera(), estudianteRepository.contarPorEstado());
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