package com.empresa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.empresa.entity.Curso;
import com.empresa.repository.CursoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CursoServiceImpl implements CursoService {

    private final CursoRepository cursoRepository;

    @Override
    public List<Curso> listarCursos() {
        return cursoRepository.findAll();
    }

    @Override
    public Optional<Curso> buscarPorId(Integer id) {
        return cursoRepository.findById(id);
    }

    @Override
    public Curso registrarCurso(Curso curso) {
        if (curso.getCreditos() == null) {
            curso.setCreditos(3);
        }
        if (curso.getEstado() == null) {
            curso.setEstado("1");
        }
        return cursoRepository.save(curso);
    }

    @Override
    public void eliminarCurso(Integer id) {
        cursoRepository.deleteById(id);
    }
}