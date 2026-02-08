package com.agg.cementerio.entities;

import java.util.List;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "cementerio")
@Getter
@Setter
public class Cementerio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "Gestor_id", nullable = false)
    private Gestor gestor;

    @ManyToOne
    @JoinColumn(name = "Localidad_id", nullable = false)
    private Localidad localidad;

    @Column(name = "Nombre", nullable = false, unique = true)
    private String nombre;

    @Column(name = "Direccion", nullable = false)
    private String direccion;

    @Column(name = "Anos_max_concesion", nullable = false)
    private Integer anosMaxConcesion;

    @Column(name = "Posibilidad_renovacion", nullable = false)
    private Boolean posibilidadRenovacion;

    @Column(name = "Max_nichos", nullable = false)
    private Integer maxNichos;

    @Column(name = "Min_anos_exhumar", nullable = false)
    private Integer minAnosExhumar;

    @OneToMany(mappedBy = "cementerio", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Agrupacion> agrupaciones;
}
