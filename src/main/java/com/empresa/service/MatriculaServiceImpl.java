package com.empresa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.empresa.entity.Matricula;
import com.empresa.repository.MatriculaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MatriculaServiceImpl implements MatriculaService {

    private final  MatriculaRepository matriculaRepository;

    @Override
    public List<Matricula> listarMatriculas() {
        return matriculaRepository.findAll();
    }

    @Override
    public Optional<Matricula> buscarPorId(Integer id) {
        return matriculaRepository.findById(id);
    }

    @Override
    public Matricula registrarMatricula(Matricula matricula) {
        return matriculaRepository.save(matricula);
    }

    @Override
    public void eliminarMatricula(Integer id) {
        matriculaRepository.deleteById(id);
    }
}