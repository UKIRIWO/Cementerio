package com.agg.cementerio.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "provincia")
@Getter @Setter
public class Provincia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "Nombre", nullable = false)
    private String nombre;
}