package com.agg.cementerio.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.agg.cementerio.dto.ConcesionCrearDTO;
import com.agg.cementerio.dto.ConcesionDTO;
import com.agg.cementerio.dto.DifuntoDTO;
import com.agg.cementerio.dto.FacturaResumenDTO;
import com.agg.cementerio.dto.MisConcesionDTO;
import com.agg.cementerio.entities.Cliente;
import com.agg.cementerio.entities.Concesion;
import com.agg.cementerio.entities.Parcela;
import com.agg.cementerio.mapper.ConcesionMapper;
import com.agg.cementerio.mapper.DifuntoMapper;
import com.agg.cementerio.repositories.ClienteRepository;
import com.agg.cementerio.repositories.ConcesionRepository;
import com.agg.cementerio.repositories.DifuntoRepository;
import com.agg.cementerio.repositories.FacturaRepository;
import com.agg.cementerio.repositories.ParcelaRepository;
import com.agg.cementerio.security.AuthenticationFacade;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ConcesionService {

    private static final int CAPACIDAD_POR_CONCESION = 2;

    private final ConcesionRepository concesionRepository;
    private final ParcelaRepository parcelaRepository;
    private final ClienteRepository clienteRepository;
    private final ConcesionMapper concesionMapper;
    private final DifuntoRepository difuntoRepository;
    private final DifuntoMapper difuntoMapper;
    private final FacturaRepository facturaRepository;
    private final AuthenticationFacade authenticationFacade;

    @Transactional
    public ConcesionDTO crear(ConcesionCrearDTO dto) {
        if (dto.getParcelaId() == null) {
            throw new RuntimeException("Parcela requerida");
        }
        if (dto.getFechaInicio() == null) {
            throw new RuntimeException("Fecha de inicio requerida");
        }
        if (dto.getAnosConcesion() == null || dto.getAnosConcesion() <= 0) {
            throw new RuntimeException("Años de concesión inválidos");
        }

        String username = authenticationFacade.getAuthenticatedUser().getUsername();
        Cliente cliente = clienteRepository.findByUser_Username(username);
        if (cliente == null) {
            throw new RuntimeException("Cliente no encontrado");
        }

        Parcela parcela = parcelaRepository.findById(dto.getParcelaId())
                .orElseThrow(() -> new RuntimeException("Parcela no encontrada"));

        if (parcela.getConcesion() != null) {
            LocalDate fin = parcela.getConcesion().getFechaFin();
            if (fin == null || fin.isAfter(LocalDate.now())) {
                throw new RuntimeException("La parcela ya está ocupada");
            }
        }

        Concesion concesion = new Concesion();
        concesion.setCliente(cliente);
        concesion.setFechaInicio(dto.getFechaInicio());
        concesion.setFechaFin(dto.getFechaInicio().plusYears(dto.getAnosConcesion()));

        Concesion guardada = concesionRepository.save(concesion);

        parcela.setConcesion(guardada);
        parcelaRepository.save(parcela);

        return concesionMapper.toDTO(guardada);
    }

    public List<MisConcesionDTO> listarMisConcesiones() {
        String username = authenticationFacade.getAuthenticatedUser().getUsername();
        List<Parcela> parcelas = parcelaRepository.findByConcesion_Cliente_User_Username(username);

        return parcelas.stream().map(parcela -> {
            Concesion concesion = parcela.getConcesion();

            List<DifuntoDTO> difuntos = difuntoRepository.findByConcesion_Id(concesion.getId())
                    .stream()
                    .map(difuntoMapper::toDTO)
                    .toList();

            int actual = difuntos.size();
            String estado = actual == 0 ? "VACIO" : (actual < CAPACIDAD_POR_CONCESION ? "PARCIAL" : "COMPLETO");
            boolean activa = concesion.getFechaFin() == null || concesion.getFechaFin().isAfter(LocalDate.now());

            MisConcesionDTO dto = new MisConcesionDTO();
            dto.setConcesionId(concesion.getId());
            dto.setParcelaId(parcela.getId());
            dto.setAgrupacionNombre(parcela.getAgrupacion().getNombre());
            dto.setCementerioNombre(parcela.getAgrupacion().getCementerio().getNombre());
            dto.setFechaInicio(concesion.getFechaInicio());
            dto.setFechaFin(concesion.getFechaFin());
            dto.setActiva(activa);
            dto.setCapacidad(CAPACIDAD_POR_CONCESION);
            dto.setActual(actual);
            dto.setEstado(estado);
            dto.setDifuntos(difuntos);

            facturaRepository.findFirstByParcela_IdOrderByFechaFacturaDesc(parcela.getId())
                    .ifPresent(f -> {
                        FacturaResumenDTO fr = new FacturaResumenDTO();
                        fr.setId(f.getId());
                        fr.setFechaFactura(f.getFechaFactura());
                        fr.setTotal(f.getTotal());
                        fr.setEstado(f.getEstado().name());
                        dto.setFacturaActual(fr);
                    });

            return dto;
        }).toList();
    }
}
