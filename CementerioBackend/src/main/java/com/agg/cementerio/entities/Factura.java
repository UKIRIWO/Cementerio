package com.agg.cementerio.entities;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "factura")
@Getter
@Setter
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "Parcela_id", nullable = false)
    private Parcela parcela;

    @ManyToOne
    @JoinColumn(name = "Concesion_id")
    private Concesion concesion;

    @Column(name = "Fecha_factura", nullable = false)
    private LocalDate fechaFactura;

    @Column(name = "Total", nullable = false)
    private BigDecimal total;

    @Enumerated(EnumType.STRING)
    @Column(name = "Estado", nullable = false)
    private FacturaEstado estado;
}
