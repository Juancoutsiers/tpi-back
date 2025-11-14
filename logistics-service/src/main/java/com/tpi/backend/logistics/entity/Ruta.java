package com.tpi.backend.logistics.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "rutas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ruta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "El ID de la solicitud es obligatorio")
    @Column(nullable = false, name = "id_solicitud")
    private Long idSolicitud;

    @NotNull(message = "La cantidad de tramos es obligatoria")
    @Positive(message = "La cantidad de tramos debe ser positiva")
    @Column(nullable = false, name = "cantidad_tramos")
    private Integer cantidadTramos;

    @NotNull(message = "La cantidad de depósitos es obligatoria")
    @Column(nullable = false, name = "cantidad_depositos")
    private Integer cantidadDepositos;
}
