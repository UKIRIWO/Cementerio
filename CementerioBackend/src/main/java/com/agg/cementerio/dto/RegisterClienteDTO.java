package com.agg.cementerio.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterClienteDTO {
    private String username;
    private String email;
    private String password;

    private String nombre;
    private String apellido1;
    private String apellido2;
    private String telefono;
}