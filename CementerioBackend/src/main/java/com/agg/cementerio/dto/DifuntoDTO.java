package com.agg.cementerio.dto;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
public class DifuntoDTO {
    private Integer id;
    private String nombre;
    private String apellido1;
    private String apellido2;
    private String dni;
    private LocalDate fechaNacimiento;
    private LocalDate fechaFallecimiento;
    private Integer concesionId;
}
