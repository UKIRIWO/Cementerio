package com.agg.cementerio.services;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import com.agg.cementerio.dto.CementerioStatsDTO;
import com.agg.cementerio.dto.FacturaGestorDTO;
import com.agg.cementerio.dto.ServicioStatsDTO;
import com.agg.cementerio.entities.Factura;
import com.agg.cementerio.entities.FacturaEstado;
import com.agg.cementerio.entities.Pago;
import com.agg.cementerio.repositories.CementerioRepository;
import com.agg.cementerio.repositories.FacturaDetalleRepository;
import com.agg.cementerio.repositories.FacturaRepository;
import com.agg.cementerio.repositories.PagoRepository;
import com.agg.cementerio.security.AuthenticationFacade;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GestorFacturacionService {

    private final CementerioRepository cementerioRepository;
    private final FacturaRepository facturaRepository;
    private final FacturaDetalleRepository facturaDetalleRepository;
    private final PagoRepository pagoRepository;
    private final AuthenticationFacade authenticationFacade;

    @Transactional
    public List<FacturaGestorDTO> listarFacturas(Integer cementerioId) {
        validarPropiedadCementerio(cementerioId);

        return facturaRepository.findByParcela_Agrupacion_Cementerio_Id(cementerioId).stream()
                .map(this::mapFacturaGestor)
                .toList();
    }

    @Transactional
    public CementerioStatsDTO obtenerStats(Integer cementerioId) {
        validarPropiedadCementerio(cementerioId);

        BigDecimal gananciasTotales = facturaRepository
                .sumTotalByCementerioEstado(cementerioId, FacturaEstado.Pagada);
        BigDecimal gananciasUltimoMes = facturaRepository
                .sumTotalByCementerioEstadoDesde(cementerioId, FacturaEstado.Pagada, LocalDate.now().minusMonths(1));

        List<ServicioStatsDTO> stats = facturaDetalleRepository.statsPorServicio(cementerioId, FacturaEstado.Pagada)
                .stream()
                .map(v -> {
                    ServicioStatsDTO dto = new ServicioStatsDTO();
                    dto.setServicioId(v.getServicioId());
                    dto.setNombre(v.getNombre());
                    dto.setCantidad(v.getCantidad());
                    dto.setTotal(v.getTotal());
                    return dto;
                }).toList();

        List<ServicioStatsDTO> masContratados = stats.stream()
                .sorted(Comparator.comparing(ServicioStatsDTO::getCantidad).reversed())
                .toList();

        CementerioStatsDTO dto = new CementerioStatsDTO();
        dto.setGananciasTotales(gananciasTotales);
        dto.setGananciasUltimoMes(gananciasUltimoMes);
        dto.setServiciosMasContratados(masContratados);
        dto.setGananciasPorServicio(stats);
        return dto;
    }

    private FacturaGestorDTO mapFacturaGestor(Factura f) {
        FacturaGestorDTO dto = new FacturaGestorDTO();
        dto.setId(f.getId());
        dto.setParcelaId(f.getParcela().getId());
        dto.setConcesionId(f.getConcesion() != null ? f.getConcesion().getId() : null);
        dto.setFechaFactura(f.getFechaFactura());
        dto.setTotal(f.getTotal());
        dto.setEstado(f.getEstado().name());

        Pago pago = pagoRepository.findFirstByFactura_IdOrderByFechaPagoDesc(f.getId()).orElse(null);
        if (pago != null) {
            dto.setPagoOrderId(pago.getOrderId());
            dto.setPagoEstado(pago.getEstado().name());
            dto.setPagoFecha(pago.getFechaPago());
            dto.setPagoMetodo(pago.getMetodoPago());
        }
        return dto;
    }

    private void validarPropiedadCementerio(Integer cementerioId) {
        String username = authenticationFacade.getAuthenticatedUser().getUsername();
        boolean ok = cementerioRepository.findById(cementerioId)
                .filter(c -> c.getGestor() != null &&
                        c.getGestor().getUser() != null &&
                        username.equals(c.getGestor().getUser().getUsername()))
                .isPresent();
        if (!ok) {
            throw new RuntimeException("No tienes permisos sobre este cementerio");
        }
    }
}
