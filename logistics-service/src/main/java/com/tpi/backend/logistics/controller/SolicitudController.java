package com.tpi.backend.logistics.controller;

import com.tpi.backend.logistics.dto.SolicitudCrearDTO;
import com.tpi.backend.logistics.dto.SolicitudDTO;
import com.tpi.backend.logistics.service.SolicitudService;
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
@RequestMapping("/api/v1/solicitudes")
@RequiredArgsConstructor
@Tag(name = "Solicitudes", description = "Gestión de solicitudes de transporte")
@SecurityRequirement(name = "bearer-jwt")
public class SolicitudController {

    private final SolicitudService solicitudService;

    @PostMapping
    @PreAuthorize("hasRole('CLIENTE')")
    @Operation(summary = "Crear nueva solicitud", 
               description = "Registra una nueva solicitud de transporte de contenedor. " +
                            "Crea el cliente si no existe y el contenedor asociado")
    public ResponseEntity<SolicitudDTO> crearSolicitud(@Valid @RequestBody SolicitudCrearDTO solicitudCrearDTO) {
        SolicitudDTO nuevaSolicitud = solicitudService.crearSolicitud(solicitudCrearDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaSolicitud);
    }

    @GetMapping
    @PreAuthorize("hasRole('OPERADOR')")
    @Operation(summary = "Obtener todas las solicitudes", 
               description = "Lista todas las solicitudes con filtro opcional por estado")
    public ResponseEntity<List<SolicitudDTO>> obtenerTodasLasSolicitudes(
            @RequestParam(required = false) String estado) {
        List<SolicitudDTO> solicitudes = solicitudService.obtenerTodasLasSolicitudes(estado);
        return ResponseEntity.ok(solicitudes);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('CLIENTE') or hasRole('OPERADOR')")
    @Operation(summary = "Obtener solicitud por ID", 
               description = "Obtiene los detalles de una solicitud específica")
    public ResponseEntity<SolicitudDTO> obtenerSolicitudPorId(@PathVariable Long id) {
        SolicitudDTO solicitud = solicitudService.obtenerSolicitudPorId(id);
        return ResponseEntity.ok(solicitud);
    }

    @GetMapping("/seguimiento/{numeroSeguimiento}")
    @PreAuthorize("hasRole('CLIENTE') or hasRole('OPERADOR')")
    @Operation(summary = "Obtener solicitud por número de seguimiento", 
               description = "Busca una solicitud por su número de seguimiento único")
    public ResponseEntity<SolicitudDTO> obtenerSolicitudPorNumeroSeguimiento(
            @PathVariable String numeroSeguimiento) {
        SolicitudDTO solicitud = solicitudService.obtenerSolicitudPorNumeroSeguimiento(numeroSeguimiento);
        return ResponseEntity.ok(solicitud);
    }
}
