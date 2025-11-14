package com.tpi.backend.fleet.controller;

import com.tpi.backend.fleet.dto.CamionDTO;
import com.tpi.backend.fleet.service.CamionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/camiones")
@RequiredArgsConstructor
@Tag(name = "Camiones", description = "Gestión de flota de camiones")
@SecurityRequirement(name = "bearer-jwt")
public class CamionController {

    private final CamionService camionService;

    @PostMapping
    @PreAuthorize("hasRole('OPERADOR')")
    @Operation(summary = "Registrar nuevo camión", description = "Permite al operador registrar un nuevo camión en el sistema")
    public ResponseEntity<CamionDTO> crearCamion(@Valid @RequestBody CamionDTO camionDTO) {
        CamionDTO nuevoCamion = camionService.crearCamion(camionDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoCamion);
    }

    @GetMapping
    @PreAuthorize("hasRole('OPERADOR') or hasRole('TRANSPORTISTA')")
    @Operation(summary = "Obtener todos los camiones", description = "Lista todos los camiones con filtro opcional por disponibilidad")
    public ResponseEntity<List<CamionDTO>> obtenerTodosLosCamiones(
            @RequestParam(required = false) Boolean disponible) {
        List<CamionDTO> camiones = camionService.obtenerTodosLosCamiones(disponible);
        return ResponseEntity.ok(camiones);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('OPERADOR') or hasRole('TRANSPORTISTA')")
    @Operation(summary = "Obtener camión por ID", description = "Obtiene los detalles de un camión específico")
    public ResponseEntity<CamionDTO> obtenerCamionPorId(@PathVariable Long id) {
        CamionDTO camion = camionService.obtenerCamionPorId(id);
        return ResponseEntity.ok(camion);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('OPERADOR')")
    @Operation(summary = "Actualizar camión", description = "Actualiza la información de un camión existente")
    public ResponseEntity<CamionDTO> actualizarCamion(
            @PathVariable Long id,
            @Valid @RequestBody CamionDTO camionDTO) {
        CamionDTO camionActualizado = camionService.actualizarCamion(id, camionDTO);
        return ResponseEntity.ok(camionActualizado);
    }

    @PatchMapping("/{id}/disponibilidad")
    @PreAuthorize("hasRole('OPERADOR')")
    @Operation(summary = "Cambiar disponibilidad", description = "Actualiza la disponibilidad de un camión")
    public ResponseEntity<Void> cambiarDisponibilidad(
            @PathVariable Long id,
            @RequestBody Map<String, Boolean> request) {
        Boolean disponible = request.get("disponible");
        camionService.cambiarDisponibilidad(id, disponible);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/disponibles")
    @PreAuthorize("hasRole('OPERADOR')")
    @Operation(summary = "Obtener camiones disponibles con capacidad", 
               description = "Lista camiones disponibles que cumplen con la capacidad requerida")
    public ResponseEntity<List<CamionDTO>> obtenerCamionesDisponiblesConCapacidad(
            @RequestParam Double peso,
            @RequestParam Double volumen) {
        List<CamionDTO> camiones = camionService.obtenerCamionesDisponiblesConCapacidad(peso, volumen);
        return ResponseEntity.ok(camiones);
    }

    @GetMapping("/{id}/validar-capacidad")
    @PreAuthorize("hasRole('OPERADOR')")
    @Operation(summary = "Validar capacidad del camión", 
               description = "Verifica si el camión tiene capacidad suficiente para el peso y volumen especificados")
    public ResponseEntity<Map<String, Boolean>> validarCapacidad(
            @PathVariable Long id,
            @RequestParam Double peso,
            @RequestParam Double volumen) {
        boolean capacidadValida = camionService.validarCapacidad(id, peso, volumen);
        return ResponseEntity.ok(Map.of("capacidadValida", capacidadValida));
    }
}
