package com.agg.cementerio.dto;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdminClienteDTO {
    private Integer id;
    private String nombre;
    private String apellido1;
    private String apellido2;
    private String telefono;
    private LocalDate fechaAlta;

    private Integer userId;
    private String username;
    private String email;
    private String password;
}
