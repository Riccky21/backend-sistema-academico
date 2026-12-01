package com.empresa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.empresa.dto.CursoCantidadDto;
import com.empresa.dto.CursoConsultaDto;

import com.empresa.entity.Curso;


public interface CursoRepository extends JpaRepository<Curso, Integer> {

    @Query("""
            select new com.empresa.dto.CursoConsultaDto(
                c.idCurso, c.codigoCurso, c.nombre, n.descripcion, a.descripcion, c.creditos, c.estado)
            from Curso c
            join c.nivel n
            join c.areaCurso a
            where n.idDataCatalogo = coalesce(:idNivel, n.idDataCatalogo)
              and a.idDataCatalogo = coalesce(:idAreaCurso, a.idDataCatalogo)
            order by c.codigoCurso, c.idCurso
            """)
    List<CursoConsultaDto> consultar(@Param("idNivel") Integer idNivel, @Param("idAreaCurso") Integer idAreaCurso);

    @Query("""
            select new com.empresa.dto.CursoCantidadDto(n.descripcion, count(c))
            from Curso c
            join c.nivel n
            group by n.idDataCatalogo, n.descripcion
            order by n.idDataCatalogo
            """)
    List<CursoCantidadDto> contarPorNivel();

    @Query("""
            select new com.empresa.dto.CursoCantidadDto(a.descripcion, count(c))
            from Curso c
            join c.areaCurso a
            group by a.idDataCatalogo, a.descripcion
            order by a.idDataCatalogo
            """)
    List<CursoCantidadDto> contarPorArea();

}