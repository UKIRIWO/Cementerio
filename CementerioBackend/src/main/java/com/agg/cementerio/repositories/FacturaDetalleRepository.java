package com.agg.cementerio.repositories;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.agg.cementerio.entities.FacturaDetalle;
import com.agg.cementerio.entities.FacturaEstado;

public interface FacturaDetalleRepository extends JpaRepository<FacturaDetalle, Integer> {

    @Query("select cs.servicio.id as servicioId, cs.servicio.nombre as nombre, " +
            "sum(fd.cantidad) as cantidad, sum(fd.subtotal) as total " +
            "from FacturaDetalle fd " +
            "join fd.cementerioServicio cs " +
            "join fd.factura f " +
            "where cs.cementerio.id = :cementerioId and f.estado = :estado " +
            "group by cs.servicio.id, cs.servicio.nombre")
    List<ServicioStatsView> statsPorServicio(
            @Param("cementerioId") Integer cementerioId,
            @Param("estado") FacturaEstado estado);

    interface ServicioStatsView {
        Integer getServicioId();
        String getNombre();
        Long getCantidad();
        BigDecimal getTotal();
    }
}
