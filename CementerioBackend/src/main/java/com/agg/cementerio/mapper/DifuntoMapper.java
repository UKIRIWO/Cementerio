package com.agg.cementerio.mapper;

import com.agg.cementerio.dto.DifuntoDTO;
import com.agg.cementerio.entities.Concesion;
import com.agg.cementerio.entities.Difunto;
import org.springframework.stereotype.Component;

@Component
public class DifuntoMapper {
    public DifuntoDTO toDTO(Difunto entity) {
        if (entity == null) return null;
        DifuntoDTO dto = new DifuntoDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setApellido1(entity.getApellido1());
        dto.setApellido2(entity.getApellido2());
        dto.setDni(entity.getDni());
        dto.setFechaNacimiento(entity.getFechaNacimiento());
        dto.setFechaFallecimiento(entity.getFechaFallecimiento());
        dto.setConcesionId(entity.getConcesion().getId());
        return dto;
    }

    public Difunto toEntity(DifuntoDTO dto, Concesion concesion) {
        if (dto == null) return null;
        Difunto entity = new Difunto();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setApellido1(dto.getApellido1());
        entity.setApellido2(dto.getApellido2());
        entity.setDni(dto.getDni());
        entity.setFechaNacimiento(dto.getFechaNacimiento());
        entity.setFechaFallecimiento(dto.getFechaFallecimiento());
        entity.setConcesion(concesion);
        return entity;
    }
}