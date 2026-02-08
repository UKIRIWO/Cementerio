package com.agg.cementerio.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.agg.cementerio.dto.AdminCementerioDTO;
import com.agg.cementerio.dto.AdminClienteDTO;
import com.agg.cementerio.dto.AdminGestorDTO;
import com.agg.cementerio.services.AdminService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/gestores")
    public ResponseEntity<List<AdminGestorDTO>> listarGestores() {
        return ResponseEntity.ok(adminService.listarGestores());
    }

    @PostMapping("/gestores")
    public ResponseEntity<AdminGestorDTO> crearGestor(@RequestBody AdminGestorDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(adminService.crearGestor(dto));
    }

    @PutMapping("/gestores/{id}")
    public ResponseEntity<AdminGestorDTO> actualizarGestor(@PathVariable Integer id, @RequestBody AdminGestorDTO dto) {
        return ResponseEntity.ok(adminService.actualizarGestor(id, dto));
    }

    @DeleteMapping("/gestores/{id}")
    public ResponseEntity<Void> eliminarGestor(@PathVariable Integer id) {
        adminService.eliminarGestor(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/clientes")
    public ResponseEntity<List<AdminClienteDTO>> listarClientes() {
        return ResponseEntity.ok(adminService.listarClientes());
    }

    @PostMapping("/clientes")
    public ResponseEntity<AdminClienteDTO> crearCliente(@RequestBody AdminClienteDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(adminService.crearCliente(dto));
    }

    @PutMapping("/clientes/{id}")
    public ResponseEntity<AdminClienteDTO> actualizarCliente(@PathVariable Integer id, @RequestBody AdminClienteDTO dto) {
        return ResponseEntity.ok(adminService.actualizarCliente(id, dto));
    }

    @DeleteMapping("/clientes/{id}")
    public ResponseEntity<Void> eliminarCliente(@PathVariable Integer id) {
        adminService.eliminarCliente(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/cementerios")
    public ResponseEntity<List<AdminCementerioDTO>> listarCementerios() {
        return ResponseEntity.ok(adminService.listarCementerios());
    }

    @PostMapping("/cementerios")
    public ResponseEntity<AdminCementerioDTO> crearCementerio(@RequestBody AdminCementerioDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(adminService.crearCementerio(dto));
    }

    @PutMapping("/cementerios/{id}")
    public ResponseEntity<AdminCementerioDTO> actualizarCementerio(@PathVariable Integer id, @RequestBody AdminCementerioDTO dto) {
        return ResponseEntity.ok(adminService.actualizarCementerio(id, dto));
    }

    @DeleteMapping("/cementerios/{id}")
    public ResponseEntity<Void> eliminarCementerio(@PathVariable Integer id) {
        adminService.eliminarCementerio(id);
        return ResponseEntity.noContent().build();
    }
}
