package com.agg.cementerio.entities;

import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "agrupacion")
@Getter
@Setter
public class Agrupacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "Cementerio_id", nullable = false)
    private Cementerio cementerio;

    @ManyToOne
    @JoinColumn(name = "Tipo_Agrupacion_id", nullable = false)
    private TipoAgrupacion tipoAgrupacion;

    @Column(name = "Nombre", nullable = false)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(name = "Forma", nullable = false)
    private FormaAgrupacion forma;

    @Column(name = "Coordenadas")
    private String coordenadas;

    @OneToMany(mappedBy = "agrupacion", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Parcela> parcelas;
}
