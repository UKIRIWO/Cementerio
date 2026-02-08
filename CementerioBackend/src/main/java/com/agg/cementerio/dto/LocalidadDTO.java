package com.agg.cementerio.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LocalidadDTO {
    private Integer id;
    private String nombre;

    private Integer provinciaId;
    private String provinciaNombre;
}
