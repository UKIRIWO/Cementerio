package com.agg.cementerio.mapper;

import com.agg.cementerio.dto.CementerioDTO;
import com.agg.cementerio.entities.Cementerio;
import com.agg.cementerio.entities.Gestor;
import com.agg.cementerio.entities.Localidad;
import org.springframework.stereotype.Component;

@Component
public class CementerioMapper {

    public CementerioDTO toDTO(Cementerio entity) {
        if (entity == null) return null;

        CementerioDTO dto = new CementerioDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setDireccion(entity.getDireccion());
        dto.setMaxNichos(entity.getMaxNichos());
        dto.setAnosMaxConcesion(entity.getAnosMaxConcesion());
        dto.setPosibilidadRenovacion(entity.getPosibilidadRenovacion());
        dto.setMinAnosExhumar(entity.getMinAnosExhumar());

        dto.setIdGestor(entity.getGestor().getId());
        dto.setNombreGestor(entity.getGestor().getUser().getUsername());

        dto.setIdLocalidad(entity.getLocalidad().getId());
        dto.setNombreLocalidad(entity.getLocalidad().getNombre());

        return dto;
    }

    public Cementerio toEntity(
            CementerioDTO dto,
            Gestor gestor,
            Localidad localidad
    ) {
        if (dto == null) return null;

        Cementerio entity = new Cementerio();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setDireccion(dto.getDireccion());
        entity.setMaxNichos(dto.getMaxNichos());
        entity.setAnosMaxConcesion(dto.getAnosMaxConcesion());
        entity.setPosibilidadRenovacion(dto.getPosibilidadRenovacion());
        entity.setMinAnosExhumar(dto.getMinAnosExhumar());
        entity.setGestor(gestor);
        entity.setLocalidad(localidad);

        return entity;
    }
}
