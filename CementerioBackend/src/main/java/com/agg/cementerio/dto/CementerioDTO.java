package com.agg.cementerio.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CementerioDTO {

    private Integer id;
    private String nombre;
    private Integer usuarioId;
    private String direccion;
    private Integer maxNichos;

    private Integer anosMaxConcesion;
    private Boolean posibilidadRenovacion;
    private Integer minAnosExhumar;

    private Integer idGestor;
    private String nombreGestor;

    private Integer idLocalidad;
    private String nombreLocalidad;

    private Boolean esDueno;
}
