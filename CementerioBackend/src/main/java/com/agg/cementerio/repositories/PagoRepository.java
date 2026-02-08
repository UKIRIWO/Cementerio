package com.agg.cementerio.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agg.cementerio.entities.Pago;

public interface PagoRepository extends JpaRepository<Pago, String> {
    Optional<Pago> findFirstByFactura_IdOrderByFechaPagoDesc(Integer facturaId);
}
