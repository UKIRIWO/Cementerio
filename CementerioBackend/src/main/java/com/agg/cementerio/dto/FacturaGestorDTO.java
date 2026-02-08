package com.agg.cementerio.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FacturaGestorDTO {
    private Integer id;
    private Integer parcelaId;
    private Integer concesionId;
    private LocalDate fechaFactura;
    private BigDecimal total;
    private String estado;

    private String pagoOrderId;
    private String pagoEstado;
    private LocalDateTime pagoFecha;
    private String pagoMetodo;
}
