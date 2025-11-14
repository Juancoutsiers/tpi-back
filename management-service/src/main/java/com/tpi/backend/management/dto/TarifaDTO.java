package com.tpi.backend.management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TarifaDTO {
    private Long id;

    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;

    @NotNull(message = "El rango mínimo de peso es obligatorio")
    @PositiveOrZero(message = "El rango mínimo de peso debe ser cero o positivo")
    private Double rangoPesoMin;

    @NotNull(message = "El rango máximo de peso es obligatorio")
    @PositiveOrZero(message = "El rango máximo de peso debe ser cero o positivo")
    private Double rangoPesoMax;

    @NotNull(message = "El rango mínimo de volumen es obligatorio")
    @PositiveOrZero(message = "El rango mínimo de volumen debe ser cero o positivo")
    private Double rangoVolumenMin;

    @NotNull(message = "El rango máximo de volumen es obligatorio")
    @PositiveOrZero(message = "El rango máximo de volumen debe ser cero o positivo")
    private Double rangoVolumenMax;

    @NotNull(message = "El valor es obligatorio")
    @PositiveOrZero(message = "El valor debe ser cero o positivo")
    private Double valor;
}
