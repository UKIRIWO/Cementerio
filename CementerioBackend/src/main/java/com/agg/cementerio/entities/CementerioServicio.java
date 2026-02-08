package com.agg.cementerio.entities;

import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cementerio_servicio")
@Getter
@Setter
public class CementerioServicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "Servicio_id", nullable = false)
    private Servicio servicio;

    @ManyToOne
    @JoinColumn(name = "Cementerio_id", nullable = false)
    private Cementerio cementerio;

    @Column(name = "Precio", nullable = false)
    private BigDecimal precio;
}

