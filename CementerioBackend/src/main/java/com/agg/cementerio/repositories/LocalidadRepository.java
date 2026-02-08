package com.agg.cementerio.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agg.cementerio.entities.Localidad;

public interface LocalidadRepository extends JpaRepository<Localidad, Integer> {
    List<Localidad> findByProvincia_Id(Integer idProvincia);
}
