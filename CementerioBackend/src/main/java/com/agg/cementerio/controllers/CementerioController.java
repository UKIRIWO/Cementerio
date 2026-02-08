package com.agg.cementerio.controllers;

import com.agg.cementerio.dto.CementerioDTO;
import com.agg.cementerio.services.CementerioService;

import tools.jackson.databind.ObjectMapper;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/cementerios")
@CrossOrigin(origins = "http://localhost:4200")
public class CementerioController {

    private final CementerioService cementerioService;

    public CementerioController(CementerioService cementerioService) {
        this.cementerioService = cementerioService;
    }

    @GetMapping("/mis-cementerios")
    public ResponseEntity<List<CementerioDTO>> getMisCementerios() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        List<CementerioDTO> lista = cementerioService.listarPorGestor(username);

        return ResponseEntity.ok(lista);
    }

    @GetMapping
    public ResponseEntity<List<CementerioDTO>> getTodos() {
        return ResponseEntity.ok(cementerioService.listarTodos());
    }

    @GetMapping("/gestion/{id}")
    public ResponseEntity<CementerioDTO> getGestionar(@PathVariable Integer id) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return ResponseEntity.ok(cementerioService.obtenerParaGestion(id, username));
    }

    @PutMapping(value = "/{id}", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
    public ResponseEntity<CementerioDTO> actualizar(
            @PathVariable Integer id,
            @RequestPart("datos") String datosJson,
            @RequestPart(value = "mapa", required = false) MultipartFile archivo) throws IOException {

        ObjectMapper mapper = new ObjectMapper();
        CementerioDTO dto = mapper.readValue(datosJson, CementerioDTO.class);

        return ResponseEntity.ok(cementerioService.actualizar(id, dto, archivo));
    }

    @PostMapping(consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
    public ResponseEntity<CementerioDTO> crear(
            @RequestPart("datos") String cementerioJson,
            @RequestPart("mapa") MultipartFile archivo) throws IOException {

        ObjectMapper objectMapper = new ObjectMapper();
        CementerioDTO dto = objectMapper.readValue(cementerioJson, CementerioDTO.class);

        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return ResponseEntity.status(HttpStatus.CREATED).body(cementerioService.crearConMapa(dto, username, archivo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        cementerioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
