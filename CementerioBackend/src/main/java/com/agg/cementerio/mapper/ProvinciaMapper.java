package com.agg.cementerio.mapper;

import com.agg.cementerio.dto.ProvinciaDTO;
import com.agg.cementerio.entities.Provincia;
import org.springframework.stereotype.Component;

@Component
public class ProvinciaMapper {

    public ProvinciaDTO toDTO(Provincia entity) {
        if (entity == null) return null;

        ProvinciaDTO dto = new ProvinciaDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        return dto;
    }

    public Provincia toEntity(ProvinciaDTO dto) {
        if (dto == null) return null;

        Provincia entity = new Provincia();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        return entity;
    }
}
