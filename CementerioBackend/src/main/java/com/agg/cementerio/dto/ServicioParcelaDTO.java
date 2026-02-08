package com.agg.cementerio.dto;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ServicioParcelaDTO {
    private Integer cementerioServicioId;
    private Integer servicioId;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
}
