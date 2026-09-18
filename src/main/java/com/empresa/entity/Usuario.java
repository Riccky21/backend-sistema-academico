package com.empresa.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idUsuario")
    private Integer idUsuario;

    @Column(name = "nombres", length = 100)
    private String nombres;

    @Column(name = "apellidos", length = 100)
    private String apellidos;

    @Column(name = "dni", length = 8)
    private String dni;

    @Column(name = "login", length = 15)
    private String login;

    @Column(name = "password", length = 200)
    private String password;

    @Column(name = "correo", length = 45)
    private String correo;

    @Column(name = "fechaRegistro")
    private LocalDateTime fechaRegistro;
}
