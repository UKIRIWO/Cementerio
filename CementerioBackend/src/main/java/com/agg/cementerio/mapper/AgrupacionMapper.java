package com.agg.cementerio.mapper;

import com.agg.cementerio.dto.AgrupacionDTO;
import com.agg.cementerio.entities.Agrupacion;
import com.agg.cementerio.entities.Cementerio;
import com.agg.cementerio.entities.FormaAgrupacion;
import com.agg.cementerio.entities.TipoAgrupacion;
import org.springframework.stereotype.Component;

@Component
public class AgrupacionMapper {

    public AgrupacionDTO toDTO(Agrupacion entity) {
        if (entity == null) return null;

        AgrupacionDTO dto = new AgrupacionDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setCementerioId(entity.getCementerio().getId());
        dto.setTipoAgrupacionId(entity.getTipoAgrupacion().getId());
        dto.setCoordenadas(entity.getCoordenadas());
        
        if (entity.getForma() != null) {
            dto.setForma(entity.getForma().name());
        }

        return dto;
    }

    public Agrupacion toEntity(
            AgrupacionDTO dto,
            Cementerio cementerio,
            TipoAgrupacion tipoAgrupacion
    ) {
        if (dto == null) return null;

        Agrupacion entity = new Agrupacion();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setCementerio(cementerio);
        entity.setTipoAgrupacion(tipoAgrupacion);
        entity.setCoordenadas(dto.getCoordenadas());

        if (dto.getForma() != null) {
            try {
                entity.setForma(FormaAgrupacion.valueOf(dto.getForma().toUpperCase()));
            } catch (IllegalArgumentException e) {
                entity.setForma(FormaAgrupacion.POLIGONO);
            }
        } else {
            entity.setForma(FormaAgrupacion.POLIGONO);
        }

        return entity;
    }
}