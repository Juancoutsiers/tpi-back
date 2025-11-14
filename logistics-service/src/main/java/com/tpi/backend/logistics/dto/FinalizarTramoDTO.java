package com.tpi.backend.logistics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FinalizarTramoDTO {
    private Double kmReal;
    private String observaciones;
}
