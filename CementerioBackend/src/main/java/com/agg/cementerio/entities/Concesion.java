package com.agg.cementerio.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "concesion")
@Getter
@Setter
public class Concesion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "Cliente_id", nullable = false)
    private Cliente cliente;

    @Column(name = "Fecha_inico", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "Fecha_fin")
    private LocalDate fechaFin;
}