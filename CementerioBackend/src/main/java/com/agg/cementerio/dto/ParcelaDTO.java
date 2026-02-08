package com.agg.cementerio.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ParcelaDTO {
    private Integer id;
    private Integer agrupacionId;
    private Integer concesionId;
    private boolean ocupada;
}