package com.tpi.backend.logistics.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AsignarCamionDTO {
    @NotNull(message = "El ID del camión es obligatorio")
    private Long idCamion;
    
    private String patenteCamion;
}
