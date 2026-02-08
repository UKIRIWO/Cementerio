package com.agg.cementerio.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FacturaResumenDTO {
    private Integer id;
    private LocalDate fechaFactura;
    private BigDecimal total;
    private String estado;
}
