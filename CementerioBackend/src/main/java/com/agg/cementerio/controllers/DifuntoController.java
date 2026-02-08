package com.agg.cementerio.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.agg.cementerio.dto.DifuntoCrearDTO;
import com.agg.cementerio.dto.DifuntoDTO;
import com.agg.cementerio.services.DifuntoService;

@RestController
@RequestMapping("/api/difuntos")
public class DifuntoController {

    private final DifuntoService difuntoService;

    public DifuntoController(DifuntoService difuntoService) {
        this.difuntoService = difuntoService;
    }

    @PostMapping
    public ResponseEntity<DifuntoDTO> crear(@RequestBody DifuntoCrearDTO dto) {
        DifuntoDTO creado = difuntoService.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        difuntoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
