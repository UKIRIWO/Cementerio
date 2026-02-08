package com.agg.cementerio.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.agg.cementerio.dto.ConcesionCrearDTO;
import com.agg.cementerio.dto.ConcesionDTO;
import com.agg.cementerio.dto.MisConcesionDTO;
import com.agg.cementerio.services.ConcesionService;

@RestController
@RequestMapping("/api/concesiones")
public class ConcesionController {

    private final ConcesionService concesionService;

    public ConcesionController(ConcesionService concesionService) {
        this.concesionService = concesionService;
    }

    @PostMapping
    public ResponseEntity<ConcesionDTO> crear(@RequestBody ConcesionCrearDTO dto) {
        ConcesionDTO creado = concesionService.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @GetMapping("/mis")
    public ResponseEntity<java.util.List<MisConcesionDTO>> listarMisConcesiones() {
        return ResponseEntity.ok(concesionService.listarMisConcesiones());
    }
}
