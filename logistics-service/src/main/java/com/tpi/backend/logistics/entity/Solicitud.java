package com.tpi.backend.logistics.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "solicitudes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Solicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El número de seguimiento es obligatorio")
    @Column(nullable = false, unique = true, name = "numero_seguimiento")
    private String numeroSeguimiento;

    @NotNull(message = "El ID del contenedor es obligatorio")
    @Column(nullable = false, name = "id_contenedor")
    private Long idContenedor;

    @NotNull(message = "El ID del cliente es obligatorio")
    @Column(nullable = false, name = "id_cliente")
    private Long idCliente;

    @NotBlank(message = "La dirección de origen es obligatoria")
    @Column(nullable = false, name = "origen_direccion")
    private String origenDireccion;

    @NotNull(message = "La latitud de origen es obligatoria")
    @Column(nullable = false, name = "origen_latitud")
    private Double origenLatitud;

    @NotNull(message = "La longitud de origen es obligatoria")
    @Column(nullable = false, name = "origen_longitud")
    private Double origenLongitud;

    @NotBlank(message = "La dirección de destino es obligatoria")
    @Column(nullable = false, name = "destino_direccion")
    private String destinoDireccion;

    @NotNull(message = "La latitud de destino es obligatoria")
    @Column(nullable = false, name = "destino_latitud")
    private Double destinoLatitud;

    @NotNull(message = "La longitud de destino es obligatoria")
    @Column(nullable = false, name = "destino_longitud")
    private Double destinoLongitud;

    @NotBlank(message = "El estado es obligatorio")
    @Column(nullable = false)
    private String estado; // borrador, programada, en_transito, entregada

    @PositiveOrZero
    @Column(name = "costo_estimado")
    private Double costoEstimado;

    @PositiveOrZero
    @Column(name = "tiempo_estimado")
    private Double tiempoEstimado;

    @PositiveOrZero
    @Column(name = "costo_final")
    private Double costoFinal;

    @PositiveOrZero
    @Column(name = "tiempo_real")
    private Double tiempoReal;
}
