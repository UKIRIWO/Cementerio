package com.agg.cementerio.mapper;

import com.agg.cementerio.dto.RolDTO;
import com.agg.cementerio.entities.Rol;
import org.springframework.stereotype.Component;

@Component
public class RolMapper {

    public RolDTO toDTO(Rol entity) {
        if (entity == null) return null;

        RolDTO dto = new RolDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        return dto;
    }

    public Rol toEntity(RolDTO dto) {
        if (dto == null) return null;

        Rol entity = new Rol();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        return entity;
    }
}

