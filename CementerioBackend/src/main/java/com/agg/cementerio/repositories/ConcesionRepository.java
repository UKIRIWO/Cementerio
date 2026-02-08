package com.agg.cementerio.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agg.cementerio.entities.Concesion;

public interface ConcesionRepository extends JpaRepository<Concesion, Integer> {
    
}

