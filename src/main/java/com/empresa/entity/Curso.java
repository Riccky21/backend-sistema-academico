package com.empresa.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "curso")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idCurso")
    private Integer idCurso;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idNivel", nullable = false)
    private DataCatalogo nivel;

    @Column(name = "codigoCurso", nullable = false, length = 20)
    private String codigoCurso;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "creditos")
    private Integer creditos;

    @Column(name = "estado", length = 45)
    private String estado;
}
