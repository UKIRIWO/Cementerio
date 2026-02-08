package com.agg.cementerio.dto;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FacturaDetalleDTO {
    private Integer id;
    private Integer facturaId;
    private Integer cementerioServicioId;
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;
}
