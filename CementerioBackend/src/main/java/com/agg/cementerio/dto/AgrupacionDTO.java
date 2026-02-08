package com.agg.cementerio.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AgrupacionDTO {
    private Integer id;
    private Integer cementerioId;
    private Integer tipoAgrupacionId;
    private String nombre;
    private String coordenadas;
    private String forma;
    private boolean ocupada;
    private Integer cantidadParcelas;
}