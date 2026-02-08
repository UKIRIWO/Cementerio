package com.agg.cementerio.mapper;

import com.agg.cementerio.dto.PagoDTO;
import com.agg.cementerio.entities.Factura;
import com.agg.cementerio.entities.Pago;
import com.agg.cementerio.entities.PagoEstado;
import org.springframework.stereotype.Component;

@Component
public class PagoMapper {

    public PagoDTO toDTO(Pago entity) {
        if (entity == null) return null;

        PagoDTO dto = new PagoDTO();
        dto.setOrderId(entity.getOrderId());
        dto.setFacturaId(entity.getFactura().getId());
        dto.setImporte(entity.getImporte());
        dto.setEstado(entity.getEstado().name());
        dto.setFechaPago(entity.getFechaPago());
        dto.setMetodoPago(entity.getMetodoPago());

        return dto;
    }

    public Pago toEntity(PagoDTO dto, Factura factura) {
        if (dto == null) return null;

        Pago entity = new Pago();
        entity.setOrderId(dto.getOrderId());
        entity.setFactura(factura);
        entity.setImporte(dto.getImporte());
        if (dto.getEstado() != null) {
            entity.setEstado(PagoEstado.valueOf(dto.getEstado()));
        }
        entity.setFechaPago(dto.getFechaPago());
        entity.setMetodoPago(dto.getMetodoPago());

        return entity;
    }
}
