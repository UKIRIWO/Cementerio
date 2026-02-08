package com.agg.cementerio.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agg.cementerio.entities.Gestor;

public interface GestorRepository extends JpaRepository<Gestor, Integer> {
    Optional<Gestor> findByUser_Username(String username);
}
