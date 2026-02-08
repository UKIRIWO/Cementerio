package com.agg.cementerio.dto;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DifuntoCrearDTO {
    private Integer concesionId;
    private String nombre;
    private String apellido1;
    private String apellido2;
    private String dni;
    private LocalDate fechaNacimiento;
    private LocalDate fechaFallecimiento;
}
