package com.agg.cementerio.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ClienteDTO {
    private Integer id;
    private String nombre;
    private String apellido1;
    private String apellido2;
    private String telefono;
    private LocalDate fechaAlta;

    private Integer userId;
}
