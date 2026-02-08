package com.agg.cementerio.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.agg.cementerio.dto.PagoConfirmarDTO;
import com.agg.cementerio.dto.PagoCrearDTO;
import com.agg.cementerio.dto.PagoDTO;
import com.agg.cementerio.services.PagoService;

@RestController
@RequestMapping("/api/pagos")
public class PagoController {

    private final PagoService pagoService;

    public PagoController(PagoService pagoService) {
        this.pagoService = pagoService;
    }

    @PostMapping("/crear")
    public ResponseEntity<PagoDTO> crear(@RequestBody PagoCrearDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pagoService.crearPago(dto));
    }

    @PostMapping("/confirmar")
    public ResponseEntity<PagoDTO> confirmar(@RequestBody PagoConfirmarDTO dto) {
        return ResponseEntity.ok(pagoService.confirmarPago(dto));
    }
}
