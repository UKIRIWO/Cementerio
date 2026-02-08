package com.agg.cementerio.services;

import com.agg.cementerio.dto.AgrupacionDTO;
import com.agg.cementerio.entities.Agrupacion;
import com.agg.cementerio.entities.Cementerio;
import com.agg.cementerio.entities.Parcela;
import com.agg.cementerio.entities.TipoAgrupacion;
import com.agg.cementerio.mapper.AgrupacionMapper;
import com.agg.cementerio.repositories.AgrupacionRepository;
import com.agg.cementerio.repositories.CementerioRepository;
import com.agg.cementerio.repositories.ParcelaRepository;
import com.agg.cementerio.repositories.TipoAgrupacionRepository;
import com.agg.cementerio.security.AuthenticationFacade;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AgrupacionService {

    private final AgrupacionRepository agrupacionRepository;
    private final ParcelaRepository parcelaRepository;
    private final CementerioRepository cementerioRepository;
    private final TipoAgrupacionRepository tipoAgrupacionRepository;
    private final AgrupacionMapper mapper;
    private final AuthenticationFacade authenticationFacade;

    @Transactional(readOnly = true)
    public List<AgrupacionDTO> listarPorCementerio(Integer idCementerio) {
        return agrupacionRepository.findByCementerioId(idCementerio)
                .stream()
                .map(this::convertirADtoConEstado)
                .collect(Collectors.toList());
    }

    @Transactional
    public AgrupacionDTO guardar(AgrupacionDTO dto) {

        boolean esNueva = (dto.getId() == null);

        // 1. Validación de dueño
        if (!esNueva) {
            Agrupacion existente = agrupacionRepository.findById(dto.getId())
                    .orElseThrow(() -> new RuntimeException("La agrupación a editar no existe"));
            validarDuenio(existente.getCementerio().getId());
        } else {
            validarDuenio(dto.getCementerioId());
        }

        // 2. Buscar cementerio
        Cementerio cem = cementerioRepository.findById(dto.getCementerioId())
                .orElseThrow(() -> new RuntimeException("Cementerio no encontrado"));

        // 3. Buscar tipo de agrupación
        TipoAgrupacion tipo = tipoAgrupacionRepository.findById(dto.getTipoAgrupacionId())
                .orElseThrow(() -> new RuntimeException("Tipo de agrupación no encontrado"));

        // 4. Guardar agrupación
        Agrupacion entidad = mapper.toEntity(dto, cem, tipo);
        Agrupacion guardada = agrupacionRepository.save(entidad);

        // 5. Crear parcelas SOLO si es nueva
        if (esNueva && dto.getCantidadParcelas() != null && dto.getCantidadParcelas() > 0) {
            for (int i = 0; i < dto.getCantidadParcelas(); i++) {
                Parcela p = new Parcela();
                p.setAgrupacion(guardada);
                parcelaRepository.save(p);
            }
        }

        // 6. Devolver DTO
        return convertirADtoConEstado(guardada);
    }

    @Transactional
    public void eliminar(Integer id) {
        Agrupacion agrup = agrupacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agrupación no encontrada"));

        validarDuenio(agrup.getCementerio().getId());

        // Al llamar a este delete, JPA buscará las parcelas y las borrará primero
        agrupacionRepository.delete(agrup);
    }

    private AgrupacionDTO convertirADtoConEstado(Agrupacion entity) {
        AgrupacionDTO dto = mapper.toDTO(entity);

        long totalParcelas = parcelaRepository.countByAgrupacionId(entity.getId());

        if (totalParcelas == 0) {
            dto.setOcupada(false);
        } else {
            boolean tieneLibres = parcelaRepository.tieneParcelasLibres(entity.getId());
            dto.setOcupada(!tieneLibres);
        }

        return dto;
    }

    private void validarDuenio(Integer idCementerio) {
        String usernameActual = authenticationFacade.getAuthenticatedUser().getUsername();
        Cementerio cem = cementerioRepository.findById(idCementerio)
                .orElseThrow(() -> new RuntimeException("Cementerio no encontrado"));

        if (!cem.getGestor().getUser().getUsername().equals(usernameActual)) {
            throw new RuntimeException("No tienes permiso sobre este cementerio");
        }
    }
}