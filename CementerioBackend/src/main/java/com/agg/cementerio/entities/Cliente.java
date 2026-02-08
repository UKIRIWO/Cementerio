package com.agg.cementerio.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "cliente")
@Getter
@Setter
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "User_id", nullable = false)
    private User user;

    @Column(name = "Nombre", nullable = false)
    private String nombre;

    @Column(name = "Apellido1", nullable = false)
    private String apellido1;

    @Column(name = "Apellido2")
    private String apellido2;

    @Column(name = "Telefono")
    private String telefono;

    @Column(name = "Fecha_alta", nullable = false)
    private LocalDate fechaAlta;
}
