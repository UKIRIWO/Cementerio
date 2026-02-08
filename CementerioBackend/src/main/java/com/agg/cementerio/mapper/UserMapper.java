package com.agg.cementerio.mapper;

import com.agg.cementerio.dto.UserDTO;
import com.agg.cementerio.entities.Rol;
import com.agg.cementerio.entities.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserDTO toDTO(User entity) {
        if (entity == null) return null;

        UserDTO dto = new UserDTO();
        dto.setId(entity.getId());
        dto.setUsername(entity.getUsername());
        dto.setEmail(entity.getEmail());

        if (entity.getRol() != null) {
            dto.setRolId(entity.getRol().getId());
            dto.setRolNombre(entity.getRol().getNombre());
        }

        return dto;
    }

    public User toEntity(UserDTO dto, Rol rol) {
        if (dto == null) return null;

        User entity = new User();
        entity.setId(dto.getId());
        entity.setUsername(dto.getUsername());
        entity.setEmail(dto.getEmail());
        entity.setPassword(dto.getPassword());
        entity.setRol(rol);

        return entity;
    }
}
