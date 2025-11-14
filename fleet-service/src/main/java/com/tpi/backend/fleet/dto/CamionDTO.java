package com.tpi.backend.fleet.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CamionDTO {
    
    private Long id;

    @NotBlank(message = "La patente es obligatoria")
    private String patente;

    @NotBlank(message = "El nombre del transportista es obligatorio")
    private String nombreTransportista;

    @NotBlank(message = "El teléfono del transportista es obligatorio")
    private String telefonoTransportista;

    @NotNull(message = "La capacidad de peso es obligatoria")
    @Positive(message = "La capacidad de peso debe ser positiva")
    private Double capacidadPeso;

    @NotNull(message = "La capacidad de volumen es obligatoria")
    @Positive(message = "La capacidad de volumen debe ser positiva")
    private Double capacidadVolumen;

    @NotNull(message = "El consumo de combustible es obligatorio")
    @Positive(message = "El consumo de combustible debe ser positivo")
    private Double consumoCombustibleKm;

    @NotNull(message = "El costo por kilómetro es obligatorio")
    @Positive(message = "El costo por kilómetro debe ser positivo")
    private Double costoKm;

    @NotNull(message = "La disponibilidad es obligatoria")
    private Boolean disponible;
}
