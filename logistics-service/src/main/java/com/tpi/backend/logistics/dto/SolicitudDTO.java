package com.tpi.backend.logistics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudDTO {
    private Long id;
    private String numeroSeguimiento;
    private Long idContenedor;
    private Long idCliente;
    private String origenDireccion;
    private Double origenLatitud;
    private Double origenLongitud;
    private String destinoDireccion;
    private Double destinoLatitud;
    private Double destinoLongitud;
    private String estado;
    private Double costoEstimado;
    private Double tiempoEstimado;
    private Double costoFinal;
    private Double tiempoReal;
}
