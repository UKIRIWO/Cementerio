package com.agg.cementerio.dto;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ServicioStatsDTO {
    private Integer servicioId;
    private String nombre;
    private Long cantidad;
    private BigDecimal total;
}
