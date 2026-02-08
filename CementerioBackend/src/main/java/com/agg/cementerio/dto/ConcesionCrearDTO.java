package com.agg.cementerio.dto;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ConcesionCrearDTO {
    private Integer parcelaId;
    private LocalDate fechaInicio;
    private Integer anosConcesion;
}
