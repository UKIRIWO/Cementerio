package com.agg.cementerio.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdminGestorDTO {
    private Integer id;
    private String nombre;
    private String direccion;
    private String telefono;
    private String personaContacto;
    private String emailContacto;

    private Integer userId;
    private String username;
    private String email;
    private String password;
}
