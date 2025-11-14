package com.tpi.backend.fleet.service;

import com.tpi.backend.fleet.dto.CamionDTO;
import com.tpi.backend.fleet.entity.Camion;
import com.tpi.backend.fleet.repository.CamionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class CamionService {

    private final CamionRepository camionRepository;

    @Transactional
    public CamionDTO crearCamion(CamionDTO camionDTO) {
        log.info("Creando nuevo camión con patente: {}", camionDTO.getPatente());
        
        if (camionRepository.existsByPatente(camionDTO.getPatente())) {
            throw new RuntimeException("Ya existe un camión con la patente: " + camionDTO.getPatente());
        }
        
        Camion camion = new Camion();
        camion.setPatente(camionDTO.getPatente());
        camion.setNombreTransportista(camionDTO.getNombreTransportista());
        camion.setTelefonoTransportista(camionDTO.getTelefonoTransportista());
        camion.setCapacidadPeso(camionDTO.getCapacidadPeso());
        camion.setCapacidadVolumen(camionDTO.getCapacidadVolumen());
        camion.setConsumoCombustibleKm(camionDTO.getConsumoCombustibleKm());
        camion.setCostoKm(camionDTO.getCostoKm());
        camion.setDisponible(camionDTO.getDisponible() != null ? camionDTO.getDisponible() : true);
        
        Camion camionGuardado = camionRepository.save(camion);
        log.info("Camión creado exitosamente con ID: {}", camionGuardado.getId());
        
        return convertirADTO(camionGuardado);
    }

    @Transactional(readOnly = true)
    public List<CamionDTO> obtenerTodosLosCamiones(Boolean disponible) {
        log.info("Obteniendo camiones con filtro disponible: {}", disponible);
        
        List<Camion> camiones;
        if (disponible != null) {
            camiones = camionRepository.findByDisponible(disponible);
        } else {
            camiones = camionRepository.findAll();
        }
        
        return camiones.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public CamionDTO obtenerCamionPorId(Long id) {
        log.info("Buscando camión con ID: {}", id);
        Camion camion = camionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Camión no encontrado con ID: " + id));
        return convertirADTO(camion);
    }

    @Transactional
    public CamionDTO actualizarCamion(Long id, CamionDTO camionDTO) {
        log.info("Actualizando camión con ID: {}", id);
        
        Camion camion = camionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Camión no encontrado con ID: " + id));
        
        // Validar que no exista otra patente igual
        if (!camion.getPatente().equals(camionDTO.getPatente()) && 
            camionRepository.existsByPatente(camionDTO.getPatente())) {
            throw new RuntimeException("Ya existe un camión con la patente: " + camionDTO.getPatente());
        }
        
        camion.setPatente(camionDTO.getPatente());
        camion.setNombreTransportista(camionDTO.getNombreTransportista());
        camion.setTelefonoTransportista(camionDTO.getTelefonoTransportista());
        camion.setCapacidadPeso(camionDTO.getCapacidadPeso());
        camion.setCapacidadVolumen(camionDTO.getCapacidadVolumen());
        camion.setConsumoCombustibleKm(camionDTO.getConsumoCombustibleKm());
        camion.setCostoKm(camionDTO.getCostoKm());
        if (camionDTO.getDisponible() != null) {
            camion.setDisponible(camionDTO.getDisponible());
        }
        
        Camion camionActualizado = camionRepository.save(camion);
        log.info("Camión actualizado exitosamente con ID: {}", camionActualizado.getId());
        
        return convertirADTO(camionActualizado);
    }

    @Transactional
    public void cambiarDisponibilidad(Long id, Boolean disponible) {
        log.info("Cambiando disponibilidad del camión {} a: {}", id, disponible);
        
        Camion camion = camionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Camión no encontrado con ID: " + id));
        
        camion.setDisponible(disponible);
        camionRepository.save(camion);
        
        log.info("Disponibilidad del camión {} actualizada a: {}", id, disponible);
    }

    @Transactional(readOnly = true)
    public List<CamionDTO> obtenerCamionesDisponiblesConCapacidad(Double peso, Double volumen) {
        log.info("Buscando camiones disponibles con capacidad para peso: {} y volumen: {}", peso, volumen);
        
        List<Camion> camiones = camionRepository.findDisponiblesConCapacidad(peso, volumen);
        
        return camiones.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public boolean validarCapacidad(Long idCamion, Double peso, Double volumen) {
        log.info("Validando capacidad del camión {} para peso: {} y volumen: {}", idCamion, peso, volumen);
        
        Camion camion = camionRepository.findById(idCamion)
                .orElseThrow(() -> new RuntimeException("Camión no encontrado con ID: " + idCamion));
        
        boolean capacidadValida = camion.getCapacidadPeso() >= peso && camion.getCapacidadVolumen() >= volumen;
        
        log.info("Validación de capacidad para camión {}: {}", idCamion, capacidadValida);
        return capacidadValida;
    }

    private CamionDTO convertirADTO(Camion camion) {
        CamionDTO dto = new CamionDTO();
        dto.setId(camion.getId());
        dto.setPatente(camion.getPatente());
        dto.setNombreTransportista(camion.getNombreTransportista());
        dto.setTelefonoTransportista(camion.getTelefonoTransportista());
        dto.setCapacidadPeso(camion.getCapacidadPeso());
        dto.setCapacidadVolumen(camion.getCapacidadVolumen());
        dto.setConsumoCombustibleKm(camion.getConsumoCombustibleKm());
        dto.setCostoKm(camion.getCostoKm());
        dto.setDisponible(camion.getDisponible());
        return dto;
    }
}
