package com.agg.cementerio.entities;

import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "factura_detalle")
@Getter
@Setter
public class FacturaDetalle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "Factura_id", nullable = false)
    private Factura factura;

    @ManyToOne
    @JoinColumn(name = "Cementerio_servicio_id", nullable = false)
    private CementerioServicio cementerioServicio;

    @Column(name = "Cantidad", nullable = false)
    private Integer cantidad;

    @Column(name = "Precio_unitario", nullable = false)
    private BigDecimal precioUnitario;

    @Column(name = "Subtotal", nullable = false)
    private BigDecimal subtotal;
}
