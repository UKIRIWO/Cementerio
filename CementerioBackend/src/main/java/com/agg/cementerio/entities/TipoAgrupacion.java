package com.agg.cementerio.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tipo_agrupacion")
@Getter @Setter
public class TipoAgrupacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "Nombre", nullable = false, unique = true)
    private String nombre;
}