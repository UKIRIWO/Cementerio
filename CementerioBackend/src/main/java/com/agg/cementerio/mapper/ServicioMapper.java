package com.agg.cementerio.mapper;

import com.agg.cementerio.dto.ServicioDTO;
import com.agg.cementerio.entities.Servicio;
import org.springframework.stereotype.Component;

@Component
public class ServicioMapper {

    public ServicioDTO toDTO(Servicio entity) {
        if (entity == null) return null;

        ServicioDTO dto = new ServicioDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setDescripcion(entity.getDescripcion());
        return dto;
    }

    public Servicio toEntity(ServicioDTO dto) {
        if (dto == null) return null;

        Servicio entity = new Servicio();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setDescripcion(dto.getDescripcion());
        return entity;
    }
}
