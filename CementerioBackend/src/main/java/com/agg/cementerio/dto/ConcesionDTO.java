package com.agg.cementerio.dto;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
public class ConcesionDTO {
    private Integer id;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Integer clienteId;
}