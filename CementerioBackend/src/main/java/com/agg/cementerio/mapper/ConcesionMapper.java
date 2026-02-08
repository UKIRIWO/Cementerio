package com.agg.cementerio.mapper;

import com.agg.cementerio.dto.ConcesionDTO;
import com.agg.cementerio.entities.Cliente;
import com.agg.cementerio.entities.Concesion;
import org.springframework.stereotype.Component;

@Component
public class ConcesionMapper {
    public ConcesionDTO toDTO(Concesion entity) {
        if (entity == null) return null;
        ConcesionDTO dto = new ConcesionDTO();
        dto.setId(entity.getId());
        dto.setFechaInicio(entity.getFechaInicio());
        dto.setFechaFin(entity.getFechaFin());
        dto.setClienteId(entity.getCliente().getId());
        return dto;
    }

    public Concesion toEntity(ConcesionDTO dto, Cliente cliente) {
        if (dto == null) return null;
        Concesion entity = new Concesion();
        entity.setId(dto.getId());
        entity.setFechaInicio(dto.getFechaInicio());
        entity.setFechaFin(dto.getFechaFin());
        entity.setCliente(cliente);
        return entity;
    }
}
