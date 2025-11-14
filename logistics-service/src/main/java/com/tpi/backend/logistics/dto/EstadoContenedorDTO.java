package com.tpi.backend.logistics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstadoContenedorDTO {
    private Long idContenedor;
    private String codigoContenedor;
    private String estado;
    private String ubicacionActual;
    private String origenDireccion;
    private String destinoDireccion;
    private Double costoEstimado;
    private Double tiempoEstimado;
    private TramoActivoDTO tramoActivo;
}
