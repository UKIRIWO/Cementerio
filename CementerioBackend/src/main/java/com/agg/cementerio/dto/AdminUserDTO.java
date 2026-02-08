package com.agg.cementerio.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdminUserDTO {
    private Integer id;
    private String username;
    private String email;
    private String password;
    private String rolNombre;
}
