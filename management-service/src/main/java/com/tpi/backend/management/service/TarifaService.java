package com.tpi.backend.management.service;

import com.tpi.backend.management.dto.TarifaDTO;
import com.tpi.backend.management.entity.Tarifa;
import com.tpi.backend.management.repository.TarifaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class TarifaService {

    private final TarifaRepository tarifaRepository;

    @Transactional
    public TarifaDTO crearTarifa(TarifaDTO tarifaDTO) {
        log.info("Creando nueva tarifa: {}", tarifaDTO.getDescripcion());
        
        Tarifa tarifa = new Tarifa();
        tarifa.setDescripcion(tarifaDTO.getDescripcion());
        tarifa.setRangoPesoMin(tarifaDTO.getRangoPesoMin());
        tarifa.setRangoPesoMax(tarifaDTO.getRangoPesoMax());
        tarifa.setRangoVolumenMin(tarifaDTO.getRangoVolumenMin());
        tarifa.setRangoVolumenMax(tarifaDTO.getRangoVolumenMax());
        tarifa.setValor(tarifaDTO.getValor());
        
        Tarifa tarifaGuardada = tarifaRepository.save(tarifa);
        log.info("Tarifa creada exitosamente con ID: {}", tarifaGuardada.getId());
        
        return convertirADTO(tarifaGuardada);
    }

    @Transactional(readOnly = true)
    public List<TarifaDTO> obtenerTodasLasTarifas() {
        log.info("Obteniendo todas las tarifas");
        return tarifaRepository.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public TarifaDTO obtenerTarifaPorId(Long id) {
        log.info("Buscando tarifa con ID: {}", id);
        Tarifa tarifa = tarifaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarifa no encontrada con ID: " + id));
        return convertirADTO(tarifa);
    }

    @Transactional
    public TarifaDTO actualizarTarifa(Long id, TarifaDTO tarifaDTO) {
        log.info("Actualizando tarifa con ID: {}", id);
        
        Tarifa tarifa = tarifaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarifa no encontrada con ID: " + id));
        
        tarifa.setDescripcion(tarifaDTO.getDescripcion());
        tarifa.setRangoPesoMin(tarifaDTO.getRangoPesoMin());
        tarifa.setRangoPesoMax(tarifaDTO.getRangoPesoMax());
        tarifa.setRangoVolumenMin(tarifaDTO.getRangoVolumenMin());
        tarifa.setRangoVolumenMax(tarifaDTO.getRangoVolumenMax());
        tarifa.setValor(tarifaDTO.getValor());
        
        Tarifa tarifaActualizada = tarifaRepository.save(tarifa);
        log.info("Tarifa actualizada exitosamente con ID: {}", tarifaActualizada.getId());
        
        return convertirADTO(tarifaActualizada);
    }

    private TarifaDTO convertirADTO(Tarifa tarifa) {
        TarifaDTO dto = new TarifaDTO();
        dto.setId(tarifa.getId());
        dto.setDescripcion(tarifa.getDescripcion());
        dto.setRangoPesoMin(tarifa.getRangoPesoMin());
        dto.setRangoPesoMax(tarifa.getRangoPesoMax());
        dto.setRangoVolumenMin(tarifa.getRangoVolumenMin());
        dto.setRangoVolumenMax(tarifa.getRangoVolumenMax());
        dto.setValor(tarifa.getValor());
        return dto;
    }
}
