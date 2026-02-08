package com.agg.cementerio.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.agg.cementerio.dto.CementerioStatsDTO;
import com.agg.cementerio.dto.FacturaGestorDTO;
import com.agg.cementerio.services.GestorFacturacionService;

@RestController
@RequestMapping("/api/gestor/cementerios")
public class GestorFacturacionController {

    private final GestorFacturacionService service;

    public GestorFacturacionController(GestorFacturacionService service) {
        this.service = service;
    }

    @GetMapping("/{id}/facturas")
    public ResponseEntity<List<FacturaGestorDTO>> listarFacturas(@PathVariable Integer id) {
        return ResponseEntity.ok(service.listarFacturas(id));
    }

    @GetMapping("/{id}/stats")
    public ResponseEntity<CementerioStatsDTO> stats(@PathVariable Integer id) {
        return ResponseEntity.ok(service.obtenerStats(id));
    }
}
