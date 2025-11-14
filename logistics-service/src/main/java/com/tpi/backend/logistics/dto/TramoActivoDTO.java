package com.tpi.backend.logistics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TramoActivoDTO {
    private Long idTramo;
    private String origen;
    private String destino;
    private String estado;
    private String patenteCamion;
    private LocalDateTime fechaInicioEstimada;
    private LocalDateTime fechaFinEstimada;
}
