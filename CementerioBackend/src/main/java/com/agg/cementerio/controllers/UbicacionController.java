package com.agg.cementerio.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.agg.cementerio.entities.Localidad;
import com.agg.cementerio.entities.Provincia;
import com.agg.cementerio.repositories.LocalidadRepository;
import com.agg.cementerio.repositories.ProvinciaRepository;

@RestController
@RequestMapping("/api/ubicacion")
@CrossOrigin(origins = "http://localhost:4200")
public class UbicacionController {

    @Autowired
    private ProvinciaRepository provinciaRepo;

    @Autowired
    private LocalidadRepository localidadRepo;

    @GetMapping("/provincias")
    public List<Provincia> listarProvincias() {
        return provinciaRepo.findAll();
    }

    @GetMapping("/provincias/{idProvincia}/localidades")
    public List<Localidad> listarLocalidades(@PathVariable Integer idProvincia) {
        return localidadRepo.findByProvincia_Id(idProvincia);
    }
}
