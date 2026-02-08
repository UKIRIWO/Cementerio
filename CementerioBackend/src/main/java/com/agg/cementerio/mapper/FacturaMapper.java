package com.agg.cementerio.mapper;

import com.agg.cementerio.dto.FacturaDTO;
import com.agg.cementerio.entities.Concesion;
import com.agg.cementerio.entities.Factura;
import com.agg.cementerio.entities.FacturaEstado;
import com.agg.cementerio.entities.Parcela;
import org.springframework.stereotype.Component;

@Component
public class FacturaMapper {

    public FacturaDTO toDTO(Factura entity) {
        if (entity == null) return null;

        FacturaDTO dto = new FacturaDTO();
        dto.setId(entity.getId());
        dto.setParcelaId(entity.getParcela().getId());
        dto.setConcesionId(entity.getConcesion() != null ? entity.getConcesion().getId() : null);
        dto.setFechaFactura(entity.getFechaFactura());
        dto.setTotal(entity.getTotal());
        dto.setEstado(entity.getEstado().name());
        return dto;
    }

    public Factura toEntity(FacturaDTO dto, Parcela parcela, Concesion concesion) {
        if (dto == null) return null;

        Factura entity = new Factura();
        entity.setId(dto.getId());
        entity.setParcela(parcela);
        entity.setConcesion(concesion);
        entity.setFechaFactura(dto.getFechaFactura());
        entity.setTotal(dto.getTotal());
        if (dto.getEstado() != null) {
            entity.setEstado(FacturaEstado.valueOf(dto.getEstado()));
        }
        return entity;
    }
}
