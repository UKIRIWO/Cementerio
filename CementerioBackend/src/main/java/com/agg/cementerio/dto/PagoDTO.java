package com.agg.cementerio.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PagoDTO {
    private String orderId;
    private Integer facturaId;
    private java.math.BigDecimal importe;
    private String estado;
    private java.time.LocalDateTime fechaPago;
    private String metodoPago;
}
