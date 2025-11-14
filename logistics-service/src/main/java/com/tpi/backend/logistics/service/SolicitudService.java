package com.tpi.backend.logistics.service;

import com.tpi.backend.logistics.dto.*;
import com.tpi.backend.logistics.entity.Solicitud;
import com.tpi.backend.logistics.repository.SolicitudRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class SolicitudService {

    private final SolicitudRepository solicitudRepository;
    private final WebClient.Builder webClientBuilder;

    @Transactional
    public SolicitudDTO crearSolicitud(SolicitudCrearDTO dto) {
        log.info("Creando nueva solicitud para cliente: {}", dto.getEmailCliente());

        // Generar número de seguimiento único
        String numeroSeguimiento = generarNumeroSeguimiento();

        // Crear solicitud en estado "borrador"
        Solicitud solicitud = new Solicitud();
        solicitud.setNumeroSeguimiento(numeroSeguimiento);
        solicitud.setIdCliente(0L); // Se actualizará después de crear el cliente
        solicitud.setIdContenedor(0L); // Se actualizará después de crear el contenedor
        solicitud.setOrigenDireccion(dto.getOrigenDireccion());
        solicitud.setOrigenLatitud(dto.getOrigenLatitud());
        solicitud.setOrigenLongitud(dto.getOrigenLongitud());
        solicitud.setDestinoDireccion(dto.getDestinoDireccion());
        solicitud.setDestinoLatitud(dto.getDestinoLatitud());
        solicitud.setDestinoLongitud(dto.getDestinoLongitud());
        solicitud.setEstado("borrador");

        Solicitud solicitudGuardada = solicitudRepository.save(solicitud);
        log.info("Solicitud creada con ID: {} y número de seguimiento: {}", 
                 solicitudGuardada.getId(), numeroSeguimiento);

        return convertirADTO(solicitudGuardada);
    }

    @Transactional(readOnly = true)
    public List<SolicitudDTO> obtenerTodasLasSolicitudes(String estado) {
        log.info("Obteniendo solicitudes con filtro estado: {}", estado);

        List<Solicitud> solicitudes;
        if (estado != null && !estado.isEmpty()) {
            solicitudes = solicitudRepository.findByEstado(estado);
        } else {
            solicitudes = solicitudRepository.findAll();
        }

        return solicitudes.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public SolicitudDTO obtenerSolicitudPorId(Long id) {
        log.info("Buscando solicitud con ID: {}", id);
        Solicitud solicitud = solicitudRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Solicitud no encontrada con ID: " + id));
        return convertirADTO(solicitud);
    }

    @Transactional(readOnly = true)
    public SolicitudDTO obtenerSolicitudPorNumeroSeguimiento(String numeroSeguimiento) {
        log.info("Buscando solicitud con número de seguimiento: {}", numeroSeguimiento);
        Solicitud solicitud = solicitudRepository.findByNumeroSeguimiento(numeroSeguimiento)
                .orElseThrow(() -> new RuntimeException("Solicitud no encontrada con número: " + numeroSeguimiento));
        return convertirADTO(solicitud);
    }

    @Transactional
    public void actualizarEstadoSolicitud(Long id, String nuevoEstado) {
        log.info("Actualizando estado de solicitud {} a: {}", id, nuevoEstado);
        
        Solicitud solicitud = solicitudRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Solicitud no encontrada con ID: " + id));
        
        solicitud.setEstado(nuevoEstado);
        solicitudRepository.save(solicitud);
        
        log.info("Estado de solicitud {} actualizado a: {}", id, nuevoEstado);
    }

    @Transactional
    public void actualizarCostosYTiempos(Long id, Double costoFinal, Double tiempoReal) {
        log.info("Actualizando costos y tiempos finales de solicitud {}", id);
        
        Solicitud solicitud = solicitudRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Solicitud no encontrada con ID: " + id));
        
        solicitud.setCostoFinal(costoFinal);
        solicitud.setTiempoReal(tiempoReal);
        solicitud.setEstado("entregada");
        solicitudRepository.save(solicitud);
        
        log.info("Solicitud {} finalizada. Costo final: {}, Tiempo real: {}", id, costoFinal, tiempoReal);
    }

    private String generarNumeroSeguimiento() {
        return "TPI-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private SolicitudDTO convertirADTO(Solicitud solicitud) {
        SolicitudDTO dto = new SolicitudDTO();
        dto.setId(solicitud.getId());
        dto.setNumeroSeguimiento(solicitud.getNumeroSeguimiento());
        dto.setIdContenedor(solicitud.getIdContenedor());
        dto.setIdCliente(solicitud.getIdCliente());
        dto.setOrigenDireccion(solicitud.getOrigenDireccion());
        dto.setOrigenLatitud(solicitud.getOrigenLatitud());
        dto.setOrigenLongitud(solicitud.getOrigenLongitud());
        dto.setDestinoDireccion(solicitud.getDestinoDireccion());
        dto.setDestinoLatitud(solicitud.getDestinoLatitud());
        dto.setDestinoLongitud(solicitud.getDestinoLongitud());
        dto.setEstado(solicitud.getEstado());
        dto.setCostoEstimado(solicitud.getCostoEstimado());
        dto.setTiempoEstimado(solicitud.getTiempoEstimado());
        dto.setCostoFinal(solicitud.getCostoFinal());
        dto.setTiempoReal(solicitud.getTiempoReal());
        return dto;
    }
}
