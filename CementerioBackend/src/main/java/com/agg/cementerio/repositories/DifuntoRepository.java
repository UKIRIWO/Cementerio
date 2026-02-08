package com.agg.cementerio.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agg.cementerio.entities.Difunto;

public interface DifuntoRepository extends JpaRepository<Difunto, Integer> {
    List<Difunto> findByConcesion_Id(Integer concesionId);
    long countByConcesion_Id(Integer concesionId);
}
