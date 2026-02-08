package com.agg.cementerio.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.agg.cementerio.dto.FacturaCrearDTO;
import com.agg.cementerio.dto.FacturaDTO;
import com.agg.cementerio.dto.ServicioParcelaDTO;
import com.agg.cementerio.services.FacturacionService;

@RestController
@RequestMapping("/api/facturacion")
public class FacturacionController {

    private final FacturacionService facturacionService;

    public FacturacionController(FacturacionService facturacionService) {
        this.facturacionService = facturacionService;
    }

    @GetMapping("/servicios/parcela/{parcelaId}")
    public ResponseEntity<List<ServicioParcelaDTO>> listarServicios(@PathVariable Integer parcelaId) {
        return ResponseEntity.ok(facturacionService.listarServiciosPorParcela(parcelaId));
    }

    @PostMapping("/facturas")
    public ResponseEntity<FacturaDTO> crearFactura(@RequestBody FacturaCrearDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(facturacionService.crearFactura(dto));
    }
}
