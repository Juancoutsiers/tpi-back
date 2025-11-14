package com.tpi.backend.management.controller;

import com.tpi.backend.management.dto.TarifaDTO;
import com.tpi.backend.management.service.TarifaService;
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

@RestController
@RequestMapping("/api/v1/tarifas")
@RequiredArgsConstructor
@Tag(name = "Tarifas", description = "Gestión de tarifas")
@SecurityRequirement(name = "bearer-jwt")
public class TarifaController {

    private final TarifaService tarifaService;

    @PostMapping
    @PreAuthorize("hasRole('OPERADOR')")
    @Operation(summary = "Registrar nueva tarifa", description = "Permite al operador registrar una nueva tarifa")
    public ResponseEntity<TarifaDTO> crearTarifa(@Valid @RequestBody TarifaDTO tarifaDTO) {
        TarifaDTO nuevaTarifa = tarifaService.crearTarifa(tarifaDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaTarifa);
    }

    @GetMapping
    @PreAuthorize("hasRole('OPERADOR')")
    @Operation(summary = "Obtener todas las tarifas", description = "Lista todas las tarifas configuradas")
    public ResponseEntity<List<TarifaDTO>> obtenerTodasLasTarifas() {
        List<TarifaDTO> tarifas = tarifaService.obtenerTodasLasTarifas();
        return ResponseEntity.ok(tarifas);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('OPERADOR')")
    @Operation(summary = "Obtener tarifa por ID", description = "Obtiene el detalle de una tarifa específica")
    public ResponseEntity<TarifaDTO> obtenerTarifaPorId(@PathVariable Long id) {
        TarifaDTO tarifa = tarifaService.obtenerTarifaPorId(id);
        return ResponseEntity.ok(tarifa);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('OPERADOR')")
    @Operation(summary = "Actualizar tarifa", description = "Actualiza una tarifa existente")
    public ResponseEntity<TarifaDTO> actualizarTarifa(
            @PathVariable Long id,
            @Valid @RequestBody TarifaDTO tarifaDTO) {
        TarifaDTO tarifaActualizada = tarifaService.actualizarTarifa(id, tarifaDTO);
        return ResponseEntity.ok(tarifaActualizada);
    }
}
