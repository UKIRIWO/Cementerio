package com.agg.cementerio.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterGestorDTO {
    private String username;
    private String email;
    private String password;

    private String nombre;
    private String direccion;
    private String telefono;
    private String personaContacto;
    private String emailContacto;
}
