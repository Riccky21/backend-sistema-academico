package com.empresa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.empresa.dto.MatriculaCantidadDto;
import com.empresa.dto.MatriculaConsultaDto;

import com.empresa.entity.Matricula;


public interface MatriculaRepository extends JpaRepository<Matricula, Integer> {

    @Query("""
            select new com.empresa.dto.MatriculaConsultaDto(
                m.idMatricula, e.codigoEstudiante, trim(concat(coalesce(u.nombres, ''), ' ', coalesce(u.apellidos, ''))),
                c.nombre, s.aula, p.descripcion, estado.descripcion, m.fechaMatricula, m.montoPago)
            from Matricula m
            join m.estudiante e
            join e.usuario u
            join m.seccion s
            join s.curso c
            join s.periodo p
            join m.estadoMatricula estado
            where (:idEstudiante is null or e.idEstudiante = :idEstudiante)
              and (:idEstadoMatricula is null or estado.idDataCatalogo = :idEstadoMatricula)
            order by m.fechaMatricula desc, m.idMatricula desc
            """)
    List<MatriculaConsultaDto> consultar(
            @Param("idEstudiante") Integer idEstudiante,
            @Param("idEstadoMatricula") Integer idEstadoMatricula);

    @Query("""
            select new com.empresa.dto.MatriculaCantidadDto(estado.descripcion, count(m))
            from Matricula m
            join m.estadoMatricula estado
            group by estado.idDataCatalogo, estado.descripcion
            order by estado.idDataCatalogo
            """)
    List<MatriculaCantidadDto> contarPorEstado();

    @Query("""
            select new com.empresa.dto.MatriculaCantidadDto(periodo.descripcion, count(m))
            from Matricula m
            join m.seccion s
            join s.periodo periodo
            group by periodo.idDataCatalogo, periodo.descripcion
            order by periodo.descripcion, periodo.idDataCatalogo
            """)
    List<MatriculaCantidadDto> contarPorPeriodo();
}