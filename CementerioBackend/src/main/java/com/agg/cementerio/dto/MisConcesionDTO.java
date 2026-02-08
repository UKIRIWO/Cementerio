package com.agg.cementerio.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MisConcesionDTO {
    private Integer concesionId;
    private Integer parcelaId;
    private String agrupacionNombre;
    private String cementerioNombre;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private boolean activa;
    private int capacidad;
    private int actual;
    private String estado;
    private List<DifuntoDTO> difuntos;
    private FacturaResumenDTO facturaActual;
}
