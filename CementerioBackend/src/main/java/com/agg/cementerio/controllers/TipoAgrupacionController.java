package com.agg.cementerio.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.agg.cementerio.entities.TipoAgrupacion;
import com.agg.cementerio.repositories.TipoAgrupacionRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/tipos-agrupacion")
@RequiredArgsConstructor
public class TipoAgrupacionController {
    private final TipoAgrupacionRepository repository;

    @GetMapping
    public ResponseEntity<List<TipoAgrupacion>> listarTodos() {
        return ResponseEntity.ok(repository.findAll());
    }
}
