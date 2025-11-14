package com.tpi.backend.management.controller;

import com.tpi.backend.management.dto.DepositoDTO;
import com.tpi.backend.management.service.DepositoService;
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
@RequestMapping("/api/v1/depositos")
@RequiredArgsConstructor
@Tag(name = "Depósitos", description = "Gestión de depósitos")
@SecurityRequirement(name = "bearer-jwt")
public class DepositoController {

    private final DepositoService depositoService;

    @PostMapping
    @PreAuthorize("hasRole('OPERADOR')")
    @Operation(summary = "Registrar nuevo depósito", description = "Permite al operador registrar un nuevo depósito")
    public ResponseEntity<DepositoDTO> crearDeposito(@Valid @RequestBody DepositoDTO depositoDTO) {
        DepositoDTO nuevoDeposito = depositoService.crearDeposito(depositoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoDeposito);
    }

    @GetMapping
    @PreAuthorize("hasRole('OPERADOR')")
    @Operation(summary = "Obtener todos los depósitos", description = "Lista todos los depósitos registrados")
    public ResponseEntity<List<DepositoDTO>> obtenerTodosLosDepositos() {
        List<DepositoDTO> depositos = depositoService.obtenerTodosLosDepositos();
        return ResponseEntity.ok(depositos);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('OPERADOR')")
    @Operation(summary = "Obtener depósito por ID", description = "Obtiene los detalles de un depósito específico")
    public ResponseEntity<DepositoDTO> obtenerDepositoPorId(@PathVariable Long id) {
        DepositoDTO deposito = depositoService.obtenerDepositoPorId(id);
        return ResponseEntity.ok(deposito);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('OPERADOR')")
    @Operation(summary = "Actualizar depósito", description = "Actualiza la información de un depósito existente")
    public ResponseEntity<DepositoDTO> actualizarDeposito(
            @PathVariable Long id,
            @Valid @RequestBody DepositoDTO depositoDTO) {
        DepositoDTO depositoActualizado = depositoService.actualizarDeposito(id, depositoDTO);
        return ResponseEntity.ok(depositoActualizado);
    }
}
