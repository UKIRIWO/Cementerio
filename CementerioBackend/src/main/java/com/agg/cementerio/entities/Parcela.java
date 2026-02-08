package com.agg.cementerio.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "parcela")
@Getter
@Setter
public class Parcela {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "Agrupacion_id", nullable = false)
    private Agrupacion agrupacion;

    @ManyToOne
    @JoinColumn(name = "Concesion_id")
    private Concesion concesion;

}
