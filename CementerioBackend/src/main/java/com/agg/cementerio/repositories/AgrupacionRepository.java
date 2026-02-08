package com.agg.cementerio.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agg.cementerio.entities.Agrupacion;

public interface AgrupacionRepository extends JpaRepository<Agrupacion, Integer> {
    List<Agrupacion> findByCementerioId(Integer cementerioId);
}
