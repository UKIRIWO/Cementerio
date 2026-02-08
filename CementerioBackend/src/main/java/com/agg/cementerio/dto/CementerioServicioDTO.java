package com.agg.cementerio.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CementerioServicioDTO {
    private Integer id;
    private java.math.BigDecimal precio;

    private Integer cementerioId;
    private Integer servicioId;
}
