package com.agg.cementerio.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FacturaCrearDTO {
    private Integer parcelaId;
    private List<ServicioSolicitadoDTO> servicios;
}
