package com.tpi.backend.logistics.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudCrearDTO {
    
    // Datos del cliente (se crea si no existe)
    @NotBlank(message = "El nombre del cliente es obligatorio")
    private String nombreCliente;
    
    @NotBlank(message = "El apellido del cliente es obligatorio")
    private String apellidoCliente;
    
    @NotBlank(message = "El email del cliente es obligatorio")
    private String emailCliente;
    
    @NotBlank(message = "El teléfono del cliente es obligatorio")
    private String telefonoCliente;
    
    // Datos del contenedor
    @NotBlank(message = "El código del contenedor es obligatorio")
    private String codigoContenedor;
    
    @NotNull(message = "El peso del contenedor es obligatorio")
    private Double pesoContenedor;
    
    @NotNull(message = "El volumen del contenedor es obligatorio")
    private Double volumenContenedor;
    
    // Origen
    @NotBlank(message = "La dirección de origen es obligatoria")
    private String origenDireccion;
    
    @NotNull(message = "La latitud de origen es obligatoria")
    private Double origenLatitud;
    
    @NotNull(message = "La longitud de origen es obligatoria")
    private Double origenLongitud;
    
    // Destino
    @NotBlank(message = "La dirección de destino es obligatoria")
    private String destinoDireccion;
    
    @NotNull(message = "La latitud de destino es obligatoria")
    private Double destinoLatitud;
    
    @NotNull(message = "La longitud de destino es obligatoria")
    private Double destinoLongitud;
}
