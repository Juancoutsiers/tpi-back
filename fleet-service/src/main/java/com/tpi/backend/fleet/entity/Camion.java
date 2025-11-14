package com.tpi.backend.fleet.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "camiones")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Camion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "La patente es obligatoria")
    @Column(nullable = false, unique = true)
    private String patente;

    @NotBlank(message = "El nombre del transportista es obligatorio")
    @Column(nullable = false, name = "nombre_transportista")
    private String nombreTransportista;

    @NotBlank(message = "El teléfono del transportista es obligatorio")
    @Column(nullable = false, name = "telefono_transportista")
    private String telefonoTransportista;

    @NotNull(message = "La capacidad de peso es obligatoria")
    @Positive(message = "La capacidad de peso debe ser positiva")
    @Column(nullable = false, name = "capacidad_peso")
    private Double capacidadPeso;

    @NotNull(message = "La capacidad de volumen es obligatoria")
    @Positive(message = "La capacidad de volumen debe ser positiva")
    @Column(nullable = false, name = "capacidad_volumen")
    private Double capacidadVolumen;

    @NotNull(message = "El consumo de combustible es obligatorio")
    @Positive(message = "El consumo de combustible debe ser positivo")
    @Column(nullable = false, name = "consumo_combustible_km")
    private Double consumoCombustibleKm;

    @NotNull(message = "El costo por kilómetro es obligatorio")
    @Positive(message = "El costo por kilómetro debe ser positivo")
    @Column(nullable = false, name = "costo_km")
    private Double costoKm;

    @NotNull(message = "La disponibilidad es obligatoria")
    @Column(nullable = false)
    private Boolean disponible;
}
