package com.empresa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.empresa.entity.Profesor;
import com.empresa.repository.ProfesorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProfesorServiceImpl implements ProfesorService {

    private final ProfesorRepository profesorRepository;

    @Override
    public List<Profesor> listarProfesores() {
        return profesorRepository.findAll();
    }

    @Override
    public Optional<Profesor> buscarPorId(Integer id) {
        return profesorRepository.findById(id);
    }

    @Override
    public Profesor registrarProfesor(Profesor profesor) {
        if (profesor.getEstado() == null) {
            profesor.setEstado("1");
        }
        return profesorRepository.save(profesor);
    }

    @Override
    public void eliminarProfesor(Integer id) {
        profesorRepository.deleteById(id);
    }
}