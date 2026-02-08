package com.agg.cementerio.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.agg.cementerio.dto.ParcelaDTO;
import com.agg.cementerio.repositories.ParcelaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ParcelaService {

    private final ParcelaRepository parcelaRepository;

    public List<ParcelaDTO> listarPorAgrupacion(Integer agrupacionId) {
        return parcelaRepository.findByAgrupacionId(agrupacionId).stream()
                .map(p -> {
                    ParcelaDTO dto = new ParcelaDTO();
                    dto.setId(p.getId());
                    dto.setAgrupacionId(agrupacionId);
                    boolean ocupada = p.getConcesion() != null &&
                            (p.getConcesion().getFechaFin() == null ||
                                    p.getConcesion().getFechaFin().isAfter(java.time.LocalDate.now()));

                    dto.setOcupada(ocupada);
                    return dto;
                }).collect(Collectors.toList());
    }
}
