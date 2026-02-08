package com.agg.cementerio.repositories;

import com.agg.cementerio.entities.Parcela;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ParcelaRepository extends JpaRepository<Parcela, Integer> {

    @Query("SELECT COUNT(p) > 0 FROM Parcela p " +
            "WHERE p.agrupacion.id = :agrupacionId " +
            "AND p.concesion IS NULL")
    boolean tieneParcelasLibres(@Param("agrupacionId") Integer agrupacionId);

    @Query("SELECT COUNT(p) > 0 FROM Parcela p " +
            "WHERE p.id = :parcelaId " +
            "AND p.concesion IS NOT NULL " +
            "AND (p.concesion.fechaFin IS NULL OR p.concesion.fechaFin > CURRENT_DATE)")
    boolean estaOcupada(@Param("parcelaId") Integer parcelaId);

    List<Parcela> findByAgrupacionId(Integer agrupacionId);

    long countByAgrupacionId(Integer agrupacionId);

    List<Parcela> findByConcesion_Cliente_User_Username(String username);
}
