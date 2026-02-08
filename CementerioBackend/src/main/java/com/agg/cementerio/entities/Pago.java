package com.agg.cementerio.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "pago")
@Getter
@Setter
public class Pago {

    @Id
    @Column(name = "order_id", length = 100)
    private String orderId;

    @ManyToOne
    @JoinColumn(name = "Factura_id", nullable = false)
    private Factura factura;

    @Column(name = "Importe", nullable = false)
    private BigDecimal importe;

    @Enumerated(EnumType.STRING)
    @Column(name = "Estado", nullable = false)
    private PagoEstado estado;

    @Column(name = "Fecha_pago")
    private LocalDateTime fechaPago;

    @Column(name = "Metodo_pago")
    private String metodoPago;
}

