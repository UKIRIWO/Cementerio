package com.agg.cementerio.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.agg.cementerio.dto.AgrupacionDTO;
import com.agg.cementerio.services.AgrupacionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/agrupaciones")
@RequiredArgsConstructor
public class AgrupacionController {

    private final AgrupacionService agrupacionService;

    @GetMapping("/cementerio/{id}")
    public ResponseEntity<List<AgrupacionDTO>> listarPorCementerio(@PathVariable Integer id) {
        return ResponseEntity.ok(agrupacionService.listarPorCementerio(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('GESTOR')")
    public ResponseEntity<AgrupacionDTO> guardar(@RequestBody AgrupacionDTO dto) {
        return ResponseEntity.ok(agrupacionService.guardar(dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('GESTOR')")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        agrupacionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}