package com.agg.cementerio.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "difunto")
@Getter
@Setter
public class Difunto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "Concesion_id", nullable = false)
    private Concesion concesion;

    @Column(name = "Nombre", nullable = false)
    private String nombre;

    @Column(name = "Apellido1", nullable = false)
    private String apellido1;

    @Column(name = "Apellido2")
    private String apellido2;

    @Column(name = "Dni", nullable = false, unique = true)
    private String dni;

    @Column(name = "Fecha_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;

    @Column(name = "Fecha_fallecimiento", nullable = false)
    private LocalDate fechaFallecimiento;
}
