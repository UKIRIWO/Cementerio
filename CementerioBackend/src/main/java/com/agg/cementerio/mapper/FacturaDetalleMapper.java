package com.agg.cementerio.mapper;

import com.agg.cementerio.dto.FacturaDetalleDTO;
import com.agg.cementerio.entities.CementerioServicio;
import com.agg.cementerio.entities.Factura;
import com.agg.cementerio.entities.FacturaDetalle;
import org.springframework.stereotype.Component;

@Component
public class FacturaDetalleMapper {

    public FacturaDetalleDTO toDTO(FacturaDetalle entity) {
        if (entity == null) return null;

        FacturaDetalleDTO dto = new FacturaDetalleDTO();
        dto.setId(entity.getId());
        dto.setFacturaId(entity.getFactura().getId());
        dto.setCementerioServicioId(entity.getCementerioServicio().getId());
        dto.setCantidad(entity.getCantidad());
        dto.setPrecioUnitario(entity.getPrecioUnitario());
        dto.setSubtotal(entity.getSubtotal());
        return dto;
    }

    public FacturaDetalle toEntity(FacturaDetalleDTO dto, Factura factura, CementerioServicio cemServ) {
        if (dto == null) return null;

        FacturaDetalle entity = new FacturaDetalle();
        entity.setId(dto.getId());
        entity.setFactura(factura);
        entity.setCementerioServicio(cemServ);
        entity.setCantidad(dto.getCantidad());
        entity.setPrecioUnitario(dto.getPrecioUnitario());
        entity.setSubtotal(dto.getSubtotal());
        return entity;
    }
}
