package com.agg.cementerio.mapper;

import com.agg.cementerio.dto.GestorDTO;
import com.agg.cementerio.entities.Gestor;
import com.agg.cementerio.entities.User;
import org.springframework.stereotype.Component;

@Component
public class GestorMapper {

    public GestorDTO toDTO(Gestor entity) {
        if (entity == null) return null;

        GestorDTO dto = new GestorDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setTelefono(entity.getTelefono());

        if (entity.getUser() != null) {
            dto.setUserId(entity.getUser().getId());
        }

        return dto;
    }

    public Gestor toEntity(GestorDTO dto, User user) {
        if (dto == null) return null;

        Gestor entity = new Gestor();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setDireccion(dto.getDireccion());
        entity.setTelefono(dto.getTelefono());
        entity.setPersonaContacto(dto.getPersonaContacto());
        entity.setEmailContacto(dto.getEmailContacto());
        entity.setUser(user);

        return entity;
    }
}
