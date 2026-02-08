package com.agg.cementerio.services;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.agg.cementerio.dto.FacturaCrearDTO;
import com.agg.cementerio.dto.FacturaDTO;
import com.agg.cementerio.dto.ServicioParcelaDTO;
import com.agg.cementerio.dto.ServicioSolicitadoDTO;
import com.agg.cementerio.entities.CementerioServicio;
import com.agg.cementerio.entities.Concesion;
import com.agg.cementerio.entities.Factura;
import com.agg.cementerio.entities.FacturaDetalle;
import com.agg.cementerio.entities.FacturaEstado;
import com.agg.cementerio.entities.Parcela;
import com.agg.cementerio.mapper.FacturaMapper;
import com.agg.cementerio.repositories.CementerioServicioRepository;
import com.agg.cementerio.repositories.FacturaDetalleRepository;
import com.agg.cementerio.repositories.FacturaRepository;
import com.agg.cementerio.repositories.ParcelaRepository;
import com.agg.cementerio.security.AuthenticationFacade;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FacturacionService {

    private final ParcelaRepository parcelaRepository;
    private final CementerioServicioRepository cementerioServicioRepository;
    private final FacturaRepository facturaRepository;
    private final FacturaDetalleRepository facturaDetalleRepository;
    private final FacturaMapper facturaMapper;
    private final AuthenticationFacade authenticationFacade;

    public List<ServicioParcelaDTO> listarServiciosPorParcela(Integer parcelaId) {
        Parcela parcela = parcelaRepository.findById(parcelaId)
                .orElseThrow(() -> new RuntimeException("Parcela no encontrada"));

        validarConcesionActiva(parcela.getConcesion());

        Integer cementerioId = parcela.getAgrupacion().getCementerio().getId();
        return cementerioServicioRepository.findByCementerio_Id(cementerioId).stream().map(cs -> {
            ServicioParcelaDTO dto = new ServicioParcelaDTO();
            dto.setCementerioServicioId(cs.getId());
            dto.setServicioId(cs.getServicio().getId());
            dto.setNombre(cs.getServicio().getNombre());
            dto.setDescripcion(cs.getServicio().getDescripcion());
            dto.setPrecio(cs.getPrecio());
            return dto;
        }).toList();
    }

    @Transactional
    public FacturaDTO crearFactura(FacturaCrearDTO dto) {
        if (dto.getParcelaId() == null) {
            throw new RuntimeException("Parcela requerida");
        }
        if (dto.getServicios() == null || dto.getServicios().isEmpty()) {
            throw new RuntimeException("Servicios requeridos");
        }

        Parcela parcela = parcelaRepository.findById(dto.getParcelaId())
                .orElseThrow(() -> new RuntimeException("Parcela no encontrada"));

        validarConcesionActiva(parcela.getConcesion());
        validarSinFacturaPendiente(parcela.getId());

        Factura factura = new Factura();
        factura.setParcela(parcela);
        factura.setConcesion(parcela.getConcesion());
        factura.setFechaFactura(LocalDate.now());
        factura.setEstado(FacturaEstado.Pendiente);
        factura.setTotal(BigDecimal.ZERO);

        BigDecimal total = BigDecimal.ZERO;
        Factura guardada = facturaRepository.save(factura);

        Integer cementerioId = parcela.getAgrupacion().getCementerio().getId();

        for (ServicioSolicitadoDTO linea : dto.getServicios()) {
            if (linea.getCementerioServicioId() == null || linea.getCantidad() == null || linea.getCantidad() <= 0) {
                throw new RuntimeException("Línea de servicio inválida");
            }
            CementerioServicio cs = cementerioServicioRepository.findById(linea.getCementerioServicioId())
                    .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));
            if (!cs.getCementerio().getId().equals(cementerioId)) {
                throw new RuntimeException("Servicio no pertenece al cementerio de la parcela");
            }

            BigDecimal precioUnitario = cs.getPrecio();
            BigDecimal subtotal = precioUnitario.multiply(BigDecimal.valueOf(linea.getCantidad()));

            FacturaDetalle detalle = new FacturaDetalle();
            detalle.setFactura(guardada);
            detalle.setCementerioServicio(cs);
            detalle.setCantidad(linea.getCantidad());
            detalle.setPrecioUnitario(precioUnitario);
            detalle.setSubtotal(subtotal);
            facturaDetalleRepository.save(detalle);

            total = total.add(subtotal);
        }

        guardada.setTotal(total);
        Factura actualizada = facturaRepository.save(guardada);
        return facturaMapper.toDTO(actualizada);
    }

    private void validarConcesionActiva(Concesion concesion) {
        if (concesion == null) {
            throw new RuntimeException("La parcela no tiene concesión activa");
        }
        if (concesion.getFechaFin() != null && concesion.getFechaFin().isBefore(LocalDate.now())) {
            throw new RuntimeException("La concesión está caducada");
        }

        String username = authenticationFacade.getAuthenticatedUser().getUsername();
        if (concesion.getCliente() == null ||
                concesion.getCliente().getUser() == null ||
                !username.equals(concesion.getCliente().getUser().getUsername())) {
            throw new RuntimeException("No tienes permiso sobre esta concesión");
        }
    }

    private void validarSinFacturaPendiente(Integer parcelaId) {
        facturaRepository.findFirstByParcela_IdOrderByFechaFacturaDesc(parcelaId)
                .ifPresent(f -> {
                    if (f.getEstado() == FacturaEstado.Pendiente) {
                        throw new RuntimeException("Hay una factura pendiente de pago");
                    }
                });
    }
}
