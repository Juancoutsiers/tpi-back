package com.tpi.backend.logistics.controller;

import com.tpi.backend.logistics.dto.AsignarCamionDTO;
import com.tpi.backend.logistics.dto.FinalizarTramoDTO;
import com.tpi.backend.logistics.entity.Tramo;
import com.tpi.backend.logistics.service.TramoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tramos")
@RequiredArgsConstructor
@Tag(name = "Tramos", description = "Gestión de tramos de transporte")
@SecurityRequirement(name = "bearer-jwt")
public class TramoController {

    private final TramoService tramoService;

    @GetMapping
    @PreAuthorize("hasRole('OPERADOR') or hasRole('TRANSPORTISTA')")
    @Operation(summary = "Obtener tramos", 
               description = "Lista tramos con filtro opcional por estado")
    public ResponseEntity<List<Tramo>> obtenerTramos(
            @RequestParam(required = false) String estado) {
        if (estado != null) {
            List<Tramo> tramos = tramoService.obtenerTramosPorEstado(estado);
            return ResponseEntity.ok(tramos);
        }
        return ResponseEntity.ok(List.of());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('OPERADOR') or hasRole('TRANSPORTISTA')")
    @Operation(summary = "Obtener tramo por ID", 
               description = "Obtiene los detalles de un tramo específico")
    public ResponseEntity<Tramo> obtenerTramoPorId(@PathVariable Long id) {
        Tramo tramo = tramoService.obtenerTramoPorId(id);
        return ResponseEntity.ok(tramo);
    }

    @PutMapping("/{id}/asignar-camion")
    @PreAuthorize("hasRole('OPERADOR')")
    @Operation(summary = "Asignar camión a tramo", 
               description = "Asigna un camión a un tramo de transporte. " +
                            "Valida que el camión esté libre y tenga capacidad suficiente")
    public ResponseEntity<Tramo> asignarCamion(
            @PathVariable Long id,
            @Valid @RequestBody AsignarCamionDTO asignarCamionDTO) {
        Tramo tramoActualizado = tramoService.asignarCamion(id, asignarCamionDTO);
        return ResponseEntity.ok(tramoActualizado);
    }

    @PatchMapping("/{id}/iniciar")
    @PreAuthorize("hasRole('TRANSPORTISTA')")
    @Operation(summary = "Iniciar tramo", 
               description = "Marca el tramo como iniciado y registra la fecha/hora de inicio real")
    public ResponseEntity<Tramo> iniciarTramo(@PathVariable Long id) {
        Tramo tramoActualizado = tramoService.iniciarTramo(id);
        return ResponseEntity.ok(tramoActualizado);
    }

    @PatchMapping("/{id}/finalizar")
    @PreAuthorize("hasRole('TRANSPORTISTA')")
    @Operation(summary = "Finalizar tramo", 
               description = "Marca el tramo como finalizado. Si es el último tramo, " +
                            "consolida y registra el costo y tiempo real en la solicitud")
    public ResponseEntity<Tramo> finalizarTramo(
            @PathVariable Long id,
            @Valid @RequestBody FinalizarTramoDTO finalizarTramoDTO) {
        Tramo tramoActualizado = tramoService.finalizarTramo(id, finalizarTramoDTO);
        return ResponseEntity.ok(tramoActualizado);
    }

    @GetMapping("/camion/{patente}")
    @PreAuthorize("hasRole('TRANSPORTISTA') or hasRole('OPERADOR')")
    @Operation(summary = "Obtener tramos por camión", 
               description = "Lista todos los tramos asignados a un camión específico")
    public ResponseEntity<List<Tramo>> obtenerTramosPorCamion(@PathVariable String patente) {
        List<Tramo> tramos = tramoService.obtenerTramosPorCamion(patente);
        return ResponseEntity.ok(tramos);
    }

    @GetMapping("/camion/{patente}/activos")
    @PreAuthorize("hasRole('TRANSPORTISTA') or hasRole('OPERADOR')")
    @Operation(summary = "Obtener tramos activos por camión", 
               description = "Lista tramos en estado 'asignado' o 'iniciado' de un camión")
    public ResponseEntity<List<Tramo>> obtenerTramosActivosPorCamion(@PathVariable String patente) {
        List<Tramo> tramos = tramoService.obtenerTramosActivosPorCamion(patente);
        return ResponseEntity.ok(tramos);
    }
}
