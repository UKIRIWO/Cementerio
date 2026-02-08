package com.agg.cementerio.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "gestor")
@Getter @Setter
public class Gestor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "User_id", nullable = false)
    private User user;

    @Column(name = "Nombre", nullable = false, unique = true)
    private String nombre;

    @Column(name = "Direccion", nullable = false)
    private String direccion;

    @Column(name = "Telefono")
    private String telefono;

    @Column(name = "Persona_contacto")
    private String personaContacto;

    @Column(name = "Email_contacto", nullable = false)
    private String emailContacto;
}