package com.agg.cementerio.services;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.agg.cementerio.dto.PagoConfirmarDTO;
import com.agg.cementerio.dto.PagoCrearDTO;
import com.agg.cementerio.dto.PagoDTO;
import com.agg.cementerio.entities.Factura;
import com.agg.cementerio.entities.FacturaEstado;
import com.agg.cementerio.entities.Pago;
import com.agg.cementerio.entities.PagoEstado;
import com.agg.cementerio.mapper.PagoMapper;
import com.agg.cementerio.repositories.FacturaRepository;
import com.agg.cementerio.repositories.PagoRepository;
import com.agg.cementerio.security.AuthenticationFacade;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PagoService {

    private final FacturaRepository facturaRepository;
    private final PagoRepository pagoRepository;
    private final PagoMapper pagoMapper;
    private final AuthenticationFacade authenticationFacade;

    @Transactional
    public PagoDTO crearPago(PagoCrearDTO dto) {
        if (dto.getFacturaId() == null) {
            throw new RuntimeException("Factura requerida");
        }

        Factura factura = facturaRepository.findById(dto.getFacturaId())
                .orElseThrow(() -> new RuntimeException("Factura no encontrada"));

        validarPropiedadFactura(factura);

        if (factura.getEstado() != FacturaEstado.Pendiente) {
            throw new RuntimeException("La factura no está pendiente");
        }

        Pago pago = new Pago();
        pago.setOrderId(UUID.randomUUID().toString());
        pago.setFactura(factura);
        pago.setImporte(factura.getTotal());
        pago.setEstado(PagoEstado.PENDIENTE);
        pago.setFechaPago(null);
        pago.setMetodoPago(dto.getMetodoPago());

        Pago guardado = pagoRepository.save(pago);
        return pagoMapper.toDTO(guardado);
    }

    @Transactional
    public PagoDTO confirmarPago(PagoConfirmarDTO dto) {
        if (dto.getOrderId() == null || dto.getOrderId().isBlank()) {
            throw new RuntimeException("orderId requerido");
        }

        Pago pago = pagoRepository.findById(dto.getOrderId())
                .orElseThrow(() -> new RuntimeException("Pago no encontrado"));

        Factura factura = pago.getFactura();
        validarPropiedadFactura(factura);

        pago.setEstado(PagoEstado.COMPLETADO);
        pago.setFechaPago(LocalDateTime.now());
        Pago actualizado = pagoRepository.save(pago);

        factura.setEstado(FacturaEstado.Pagada);
        facturaRepository.save(factura);

        return pagoMapper.toDTO(actualizado);
    }

    private void validarPropiedadFactura(Factura factura) {
        if (factura.getConcesion() == null || factura.getConcesion().getCliente() == null ||
                factura.getConcesion().getCliente().getUser() == null) {
            throw new RuntimeException("Factura sin concesión válida");
        }
        String username = authenticationFacade.getAuthenticatedUser().getUsername();
        if (!username.equals(factura.getConcesion().getCliente().getUser().getUsername())) {
            throw new RuntimeException("No tienes permisos sobre esta factura");
        }
    }
}
