package com.agg.cementerio.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.agg.cementerio.entities.Cementerio;
import com.agg.cementerio.entities.CementerioServicio;

public interface CementerioServicioRepository extends JpaRepository<CementerioServicio, Integer> {
    @Query("SELECT c FROM Cementerio c WHERE c.gestor.user.username = :usu")
    List<Cementerio> buscarPorNombreUsuario(@Param("usu") String usu);

    List<CementerioServicio> findByCementerio_Id(Integer cementerioId);
}

