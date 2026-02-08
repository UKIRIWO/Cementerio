package com.agg.cementerio.services;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.agg.cementerio.dto.DifuntoCrearDTO;
import com.agg.cementerio.dto.DifuntoDTO;
import com.agg.cementerio.entities.Concesion;
import com.agg.cementerio.entities.Difunto;
import com.agg.cementerio.mapper.DifuntoMapper;
import com.agg.cementerio.repositories.ConcesionRepository;
import com.agg.cementerio.repositories.DifuntoRepository;
import com.agg.cementerio.security.AuthenticationFacade;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DifuntoService {

    private static final int CAPACIDAD_POR_CONCESION = 2;

    private final DifuntoRepository difuntoRepository;
    private final ConcesionRepository concesionRepository;
    private final DifuntoMapper difuntoMapper;
    private final AuthenticationFacade authenticationFacade;
    

    @Transactional
    public DifuntoDTO crear(DifuntoCrearDTO dto) {
        if (dto.getConcesionId() == null) {
            throw new RuntimeException("Concesión requerida");
        }
        if (dto.getNombre() == null || dto.getNombre().isBlank()) {
            throw new RuntimeException("Nombre requerido");
        }
        if (dto.getApellido1() == null || dto.getApellido1().isBlank()) {
            throw new RuntimeException("Apellido requerido");
        }
        if (dto.getDni() == null || dto.getDni().isBlank()) {
            throw new RuntimeException("DNI requerido");
        }
        if (dto.getFechaNacimiento() == null || dto.getFechaFallecimiento() == null) {
            throw new RuntimeException("Fechas requeridas");
        }
        if (dto.getFechaFallecimiento().isBefore(dto.getFechaNacimiento())) {
            throw new RuntimeException("Fechas inválidas");
        }

        Concesion concesion = concesionRepository.findById(dto.getConcesionId())
                .orElseThrow(() -> new RuntimeException("Concesión no encontrada"));

        validarPropiedad(concesion);

        long actuales = difuntoRepository.countByConcesion_Id(concesion.getId());
        if (actuales >= CAPACIDAD_POR_CONCESION) {
            throw new RuntimeException("Capacidad completa");
        }

        Difunto entity = new Difunto();
        entity.setConcesion(concesion);
        entity.setNombre(dto.getNombre());
        entity.setApellido1(dto.getApellido1());
        entity.setApellido2(dto.getApellido2());
        entity.setDni(dto.getDni());
        entity.setFechaNacimiento(dto.getFechaNacimiento());
        entity.setFechaFallecimiento(dto.getFechaFallecimiento());

        Difunto guardado = difuntoRepository.save(entity);
        return difuntoMapper.toDTO(guardado);
    }

    @Transactional
    public void eliminar(Integer id) {
        Difunto difunto = difuntoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Difunto no encontrado"));

        validarPropiedad(difunto.getConcesion());
        difuntoRepository.delete(difunto);
    }

    private void validarPropiedad(Concesion concesion) {
        String username = authenticationFacade.getAuthenticatedUser().getUsername();
        if (concesion.getCliente() == null ||
                concesion.getCliente().getUser() == null ||
                !username.equals(concesion.getCliente().getUser().getUsername())) {
            throw new RuntimeException("No tienes permisos sobre esta concesión");
        }

        LocalDate fin = concesion.getFechaFin();
        if (fin != null && fin.isBefore(LocalDate.now())) {
            throw new RuntimeException("Concesión caducada");
        }
    }
}
