package com.agg.cementerio.mapper;

import com.agg.cementerio.dto.ClienteDTO;
import com.agg.cementerio.entities.Cliente;
import com.agg.cementerio.entities.User;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public ClienteDTO toDTO(Cliente entity) {
        if (entity == null) return null;

        ClienteDTO dto = new ClienteDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setApellido1(entity.getApellido1());
        dto.setTelefono(entity.getTelefono());

        if (entity.getUser() != null) {
            dto.setUserId(entity.getUser().getId());
        }

        return dto;
    }

    public Cliente toEntity(ClienteDTO dto, User user) {
        if (dto == null) return null;

        Cliente entity = new Cliente();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setApellido1(dto.getApellido1());
        entity.setApellido2(dto.getApellido2());
        entity.setTelefono(dto.getTelefono());
        entity.setFechaAlta(dto.getFechaAlta());
        entity.setUser(user);

        return entity;
    }
}
