package com.agg.cementerio.dto;

import java.math.BigDecimal;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CementerioStatsDTO {
    private BigDecimal gananciasTotales;
    private BigDecimal gananciasUltimoMes;
    private List<ServicioStatsDTO> serviciosMasContratados;
    private List<ServicioStatsDTO> gananciasPorServicio;
}
