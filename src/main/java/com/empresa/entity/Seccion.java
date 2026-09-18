package com.empresa.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "seccion")
public class Seccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idSeccion")
    private Integer idSeccion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCurso", nullable = false)
    private Curso curso;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idProfesor", nullable = false)
    private Profesor profesor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idPeriodo", nullable = false)
    private DataCatalogo periodo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idJornada", nullable = false)
    private DataCatalogo jornada;

    @Column(name = "aula", length = 20)
    private String aula;

    @Column(name = "estado", length = 45)
    private String estado;
}
