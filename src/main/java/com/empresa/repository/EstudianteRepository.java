package com.empresa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.empresa.dto.EstudianteCantidadDto;
import com.empresa.dto.EstudianteConsultaDto;

import com.empresa.entity.Estudiante;


public interface EstudianteRepository extends JpaRepository<Estudiante, Integer> {

    @Query("""
            select new com.empresa.dto.EstudianteConsultaDto(
                e.idEstudiante, e.codigoEstudiante,
                trim(concat(coalesce(u.nombres, ''), ' ', coalesce(u.apellidos, ''))),
                c.descripcion, e.estado)
            from Estudiante e
            join e.usuario u
            join e.carreraCatalogo c
            where c.idDataCatalogo = coalesce(:idCarrera, c.idDataCatalogo)
              and coalesce(e.estado, '') = coalesce(:estado, e.estado, '')
            order by e.codigoEstudiante, e.idEstudiante
            """)
    List<EstudianteConsultaDto> consultar(@Param("idCarrera") Integer idCarrera, @Param("estado") String estado);

    @Query("""
            select new com.empresa.dto.EstudianteCantidadDto(c.descripcion, count(e))
            from Estudiante e
            join e.carreraCatalogo c
            group by c.idDataCatalogo, c.descripcion
            order by c.descripcion, c.idDataCatalogo
            """)
    List<EstudianteCantidadDto> contarPorCarrera();

    @Query("""
            select new com.empresa.dto.EstudianteCantidadDto(
                case when e.estado = '1' then 'Activo' when e.estado = '0' then 'Inactivo'
                     when e.estado is null then 'Sin estado' else e.estado end,
                count(e))
            from Estudiante e
            group by e.estado
            order by e.estado desc
            """)
    List<EstudianteCantidadDto> contarPorEstado();
}