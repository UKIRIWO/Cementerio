package com.agg.cementerio.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdminCementerioDTO {
    private Integer id;
    private String nombre;
    private String direccion;
    private Integer maxNichos;
    private Integer anosMaxConcesion;
    private Integer minAnosExhumar;
    private Boolean posibilidadRenovacion;

    private Integer idGestor;
    private String nombreGestor;

    private Integer idLocalidad;
    private String nombreLocalidad;
}
