package com.agg.cementerio.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.agg.cementerio.entities.Cementerio;

public interface CementerioRepository extends JpaRepository<Cementerio, Integer> {
    @Query("SELECT c FROM Cementerio c WHERE c.gestor.user.username = :usu")
    List<Cementerio> findGestorByNombreUsuario(@Param("usu") String usu);

    Optional<Cementerio> findByNombre(String nombre);
}

