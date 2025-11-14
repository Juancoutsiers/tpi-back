package com.tpi.backend.management.service;

import com.tpi.backend.management.dto.DepositoDTO;
import com.tpi.backend.management.entity.Deposito;
import com.tpi.backend.management.repository.DepositoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class DepositoService {

    private final DepositoRepository depositoRepository;

    @Transactional
    public DepositoDTO crearDeposito(DepositoDTO depositoDTO) {
        log.info("Creando nuevo depósito: {}", depositoDTO.getNombre());
        
        Deposito deposito = new Deposito();
        deposito.setNombre(depositoDTO.getNombre());
        deposito.setDireccion(depositoDTO.getDireccion());
        deposito.setLatitud(depositoDTO.getLatitud());
        deposito.setLongitud(depositoDTO.getLongitud());
        deposito.setCostoEstadiaXdia(depositoDTO.getCostoEstadiaXdia());
        
        Deposito depositoGuardado = depositoRepository.save(deposito);
        log.info("Depósito creado exitosamente con ID: {}", depositoGuardado.getId());
        
        return convertirADTO(depositoGuardado);
    }

    @Transactional(readOnly = true)
    public List<DepositoDTO> obtenerTodosLosDepositos() {
        log.info("Obteniendo todos los depósitos");
        return depositoRepository.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public DepositoDTO obtenerDepositoPorId(Long id) {
        log.info("Buscando depósito con ID: {}", id);
        Deposito deposito = depositoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Depósito no encontrado con ID: " + id));
        return convertirADTO(deposito);
    }

    @Transactional
    public DepositoDTO actualizarDeposito(Long id, DepositoDTO depositoDTO) {
        log.info("Actualizando depósito con ID: {}", id);
        
        Deposito deposito = depositoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Depósito no encontrado con ID: " + id));
        
        deposito.setNombre(depositoDTO.getNombre());
        deposito.setDireccion(depositoDTO.getDireccion());
        deposito.setLatitud(depositoDTO.getLatitud());
        deposito.setLongitud(depositoDTO.getLongitud());
        deposito.setCostoEstadiaXdia(depositoDTO.getCostoEstadiaXdia());
        
        Deposito depositoActualizado = depositoRepository.save(deposito);
        log.info("Depósito actualizado exitosamente con ID: {}", depositoActualizado.getId());
        
        return convertirADTO(depositoActualizado);
    }

    private DepositoDTO convertirADTO(Deposito deposito) {
        DepositoDTO dto = new DepositoDTO();
        dto.setId(deposito.getId());
        dto.setNombre(deposito.getNombre());
        dto.setDireccion(deposito.getDireccion());
        dto.setLatitud(deposito.getLatitud());
        dto.setLongitud(deposito.getLongitud());
        dto.setCostoEstadiaXdia(deposito.getCostoEstadiaXdia());
        return dto;
    }
}
