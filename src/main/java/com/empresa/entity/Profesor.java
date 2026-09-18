package com.empresa.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "profesor")
public class Profesor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idProfesor")
    private Integer idProfesor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idUsuario", nullable = false)
    private Usuario usuario;

    @Column(name = "codigoProfesor", nullable = false, length = 20)
    private String codigoProfesor;

    @Column(name = "especialidad", length = 100)
    private String especialidad;

    @Column(name = "estado", length = 45)
    private String estado;
}
