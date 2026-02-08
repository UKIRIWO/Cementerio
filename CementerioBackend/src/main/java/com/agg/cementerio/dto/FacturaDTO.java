package com.agg.cementerio.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FacturaDTO {
    private Integer id;
    private Integer parcelaId;
    private Integer concesionId;
    private LocalDate fechaFactura;
    private BigDecimal total;
    private String estado;
}
