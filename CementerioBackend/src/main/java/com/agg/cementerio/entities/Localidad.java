package com.agg.cementerio.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "localidad")
@Getter @Setter
public class Localidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "Provincia_id", nullable = false)
    private Provincia provincia;

    @Column(name = "Nombre", nullable = false)
    private String nombre;
}

