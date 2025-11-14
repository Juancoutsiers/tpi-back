package com.tpi.backend.logistics.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "tramos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tramo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "El ID de la ruta es obligatorio")
    @Column(nullable = false, name = "id_ruta")
    private Long idRuta;

    @Column(name = "patente_camion")
    private String patenteCamion;

    @NotBlank(message = "La descripción de origen es obligatoria")
    @Column(nullable = false, name = "origen_descripcion")
    private String origenDescripcion;

    @NotBlank(message = "La descripción de destino es obligatoria")
    @Column(nullable = false, name = "destino_descripcion")
    private String destinoDescripcion;

    @PositiveOrZero
    @Column(name = "distancia_km")
    private Double distanciaKm;

    @NotBlank(message = "El estado es obligatorio")
    @Column(nullable = false)
    private String estado; // estimado, asignado, iniciado, finalizado

    @PositiveOrZero
    @Column(name = "costo_aproximado")
    private Double costoAproximado;

    @PositiveOrZero
    @Column(name = "costo_real")
    private Double costoReal;

    @Column(name = "fecha_inicio_estimada")
    private LocalDateTime fechaInicioEstimada;

    @Column(name = "fecha_fin_estimada")
    private LocalDateTime fechaFinEstimada;

    @Column(name = "fecha_inicio_real")
    private LocalDateTime fechaInicioReal;

    @Column(name = "fecha_fin_real")
    private LocalDateTime fechaFinReal;
}
