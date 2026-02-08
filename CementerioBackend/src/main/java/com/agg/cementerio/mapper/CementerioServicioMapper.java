package com.agg.cementerio.mapper;

import com.agg.cementerio.dto.CementerioServicioDTO;
import com.agg.cementerio.entities.Cementerio;
import com.agg.cementerio.entities.CementerioServicio;
import com.agg.cementerio.entities.Servicio;
import org.springframework.stereotype.Component;

@Component
public class CementerioServicioMapper {

    public CementerioServicioDTO toDTO(CementerioServicio entity) {
        if (entity == null) return null;

        CementerioServicioDTO dto = new CementerioServicioDTO();
        dto.setId(entity.getId());
        dto.setPrecio(entity.getPrecio());
        dto.setCementerioId(entity.getCementerio().getId());
        dto.setServicioId(entity.getServicio().getId());

        return dto;
    }

    public CementerioServicio toEntity(CementerioServicioDTO dto, Cementerio cementerio, Servicio servicio) {
        if (dto == null) return null;

        CementerioServicio entity = new CementerioServicio();
        entity.setId(dto.getId());
        entity.setPrecio(dto.getPrecio());
        entity.setCementerio(cementerio);
        entity.setServicio(servicio);

        return entity;
    }
}
