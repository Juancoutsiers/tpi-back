package com.tpi.backend.management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tarifas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tarifa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "La descripción es obligatoria")
    @Column(nullable = false)
    private String descripcion;

    @NotNull(message = "El rango mínimo de peso es obligatorio")
    @PositiveOrZero(message = "El rango mínimo de peso debe ser cero o positivo")
    @Column(nullable = false, name = "rango_peso_min")
    private Double rangoPesoMin;

    @NotNull(message = "El rango máximo de peso es obligatorio")
    @PositiveOrZero(message = "El rango máximo de peso debe ser cero o positivo")
    @Column(nullable = false, name = "rango_peso_max")
    private Double rangoPesoMax;

    @NotNull(message = "El rango mínimo de volumen es obligatorio")
    @PositiveOrZero(message = "El rango mínimo de volumen debe ser cero o positivo")
    @Column(nullable = false, name = "rango_volumen_min")
    private Double rangoVolumenMin;

    @NotNull(message = "El rango máximo de volumen es obligatorio")
    @PositiveOrZero(message = "El rango máximo de volumen debe ser cero o positivo")
    @Column(nullable = false, name = "rango_volumen_max")
    private Double rangoVolumenMax;

    @NotNull(message = "El valor es obligatorio")
    @PositiveOrZero(message = "El valor debe ser cero o positivo")
    @Column(nullable = false)
    private Double valor;
}
