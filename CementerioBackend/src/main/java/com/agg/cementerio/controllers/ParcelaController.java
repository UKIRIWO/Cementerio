package com.agg.cementerio.controllers;

import com.agg.cementerio.dto.ParcelaDTO;
import com.agg.cementerio.services.ParcelaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parcelas")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class ParcelaController {

    private final ParcelaService parcelaService;

    @GetMapping("/agrupacion/{id}")
    public ResponseEntity<List<ParcelaDTO>> listarPorAgrupacion(@PathVariable Integer id) {
        return ResponseEntity.ok(parcelaService.listarPorAgrupacion(id));
    }
}