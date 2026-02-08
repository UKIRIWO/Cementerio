package com.agg.cementerio.mapper;

import com.agg.cementerio.dto.LocalidadDTO;
import com.agg.cementerio.entities.Localidad;
import com.agg.cementerio.entities.Provincia;
import org.springframework.stereotype.Component;

@Component
public class LocalidadMapper {

    public LocalidadDTO toDTO(Localidad entity) {
        if (entity == null) return null;

        LocalidadDTO dto = new LocalidadDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());

        if (entity.getProvincia() != null) {
            dto.setProvinciaId(entity.getProvincia().getId());
            dto.setProvinciaNombre(entity.getProvincia().getNombre());
        }

        return dto;
    }

    public Localidad toEntity(LocalidadDTO dto, Provincia provincia) {
        if (dto == null) return null;

        Localidad entity = new Localidad();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setProvincia(provincia);

        return entity;
    }
}
