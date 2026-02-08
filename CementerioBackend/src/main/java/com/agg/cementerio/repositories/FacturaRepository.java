package com.agg.cementerio.repositories;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.agg.cementerio.entities.Factura;
import com.agg.cementerio.entities.FacturaEstado;

public interface FacturaRepository extends JpaRepository<Factura, Integer> {
    Optional<Factura> findFirstByParcela_IdOrderByFechaFacturaDesc(Integer parcelaId);

    List<Factura> findByParcela_Agrupacion_Cementerio_Id(Integer cementerioId);

    @Query(
            "select coalesce(sum(f.total),0) from Factura f " +
            "where f.parcela.agrupacion.cementerio.id = :cementerioId and f.estado = :estado")
    BigDecimal sumTotalByCementerioEstado(@Param("cementerioId") Integer cementerioIFd,
            @Param("estado") FacturaEstado estado);

    @Query(
            "select coalesce(sum(f.total),0) from Factura f " +
            "where f.parcela.agrupacion.cementerio.id = :cementerioId and f.estado = :estado and f.fechaFactura >= :desde")
    BigDecimal sumTotalByCementerioEstadoDesde(@Param("cementerioId") Integer cementerioId,
            @Param("estado") FacturaEstado estado,
            @Param("desde") LocalDate desde);
}
