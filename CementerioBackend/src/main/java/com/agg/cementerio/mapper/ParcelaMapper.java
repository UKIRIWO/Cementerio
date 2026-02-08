package com.agg.cementerio.mapper;

import com.agg.cementerio.dto.ParcelaDTO;
import com.agg.cementerio.entities.Agrupacion;
import com.agg.cementerio.entities.Concesion;
import com.agg.cementerio.entities.Parcela;
import org.springframework.stereotype.Component;

@Component
public class ParcelaMapper {
    public ParcelaDTO toDTO(Parcela entity) {
        if (entity == null)
            return null;
        ParcelaDTO dto = new ParcelaDTO();
        dto.setId(entity.getId());
        dto.setAgrupacionId(entity.getAgrupacion().getId());
        if (entity.getConcesion() != null) {
            dto.setConcesionId(entity.getConcesion().getId());
        }
        return dto;
    }

    public Parcela toEntity(ParcelaDTO dto, Agrupacion agrupacion, Concesion concesion) {
        if (dto == null)
            return null;
        Parcela entity = new Parcela();
        entity.setId(dto.getId());
        entity.setAgrupacion(agrupacion);
        entity.setConcesion(concesion); // Puede ser null
        return entity;
    }
}
