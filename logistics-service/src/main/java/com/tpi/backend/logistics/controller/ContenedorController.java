package com.tpi.backend.logistics.controller;

import com.tpi.backend.logistics.dto.EstadoContenedorDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/contenedores")
@RequiredArgsConstructor
@Tag(name = "Contenedores", description = "Consulta de estado de contenedores")
@SecurityRequirement(name = "bearer-jwt")
public class ContenedorController {

    @GetMapping("/{id}/estado")
    @PreAuthorize("hasRole('CLIENTE')")
    @Operation(summary = "Consultar estado del contenedor", 
               description = "Permite al cliente consultar el estado actual de su contenedor, " +
                            "incluyendo ubicación y datos del tramo activo")
    public ResponseEntity<EstadoContenedorDTO> consultarEstadoContenedor(@PathVariable Long id) {
        // TODO: Implementar lógica de consulta de estado
        EstadoContenedorDTO estado = new EstadoContenedorDTO();
        estado.setIdContenedor(id);
        estado.setEstado("en_transito");
        estado.setUbicacionActual("En viaje hacia depósito intermedio");
        return ResponseEntity.ok(estado);
    }

    @GetMapping("/pendientes")
    @PreAuthorize("hasRole('OPERADOR')")
    @Operation(summary = "Consultar contenedores pendientes", 
               description = "Consulta todos los contenedores no entregados, con su estado y ubicación. " +
                            "Permite filtros opcionales")
    public ResponseEntity<List<EstadoContenedorDTO>> consultarContenedoresPendientes(
            @RequestParam(required = false) String estado) {
        // TODO: Implementar lógica de consulta de contenedores pendientes
        return ResponseEntity.ok(List.of());
    }
}
