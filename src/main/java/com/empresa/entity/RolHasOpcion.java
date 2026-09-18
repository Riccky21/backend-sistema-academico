package com.empresa.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "rol_has_opcion")
public class RolHasOpcion {

    @EmbeddedId
    private RolHasOpcionPK id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idRol")
    @JoinColumn(name = "idrol")
    private Rol rol;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idOpcion")
    @JoinColumn(name = "idopcion")
    private Opcion opcion;
}
