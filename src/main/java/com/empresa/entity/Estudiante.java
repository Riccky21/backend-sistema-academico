package com.empresa.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "estudiante")
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idEstudiante")
    private Integer idEstudiante;

    // "password" se ignora para no exponer el hash en las respuestas JSON
    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler", "password" })
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idUsuario", nullable = false)
    private Usuario usuario;

    // Relación al catálogo "Carrera". La columna de texto "carrera" se mantiene aparte.
    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCarrera", nullable = false)
    private DataCatalogo carreraCatalogo;

    @Column(name = "codigoEstudiante", nullable = false, length = 20)
    private String codigoEstudiante;

    @Column(name = "carrera", length = 100)
    private String carrera;

    @Column(name = "estado", length = 45)
    private String estado;
}
