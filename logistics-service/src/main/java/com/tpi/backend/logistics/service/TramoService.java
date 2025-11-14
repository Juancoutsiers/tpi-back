package com.tpi.backend.logistics.service;

import com.tpi.backend.logistics.entity.Tramo;
import com.tpi.backend.logistics.repository.TramoRepository;
import com.tpi.backend.logistics.dto.AsignarCamionDTO;
import com.tpi.backend.logistics.dto.FinalizarTramoDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class TramoService {

    private final TramoRepository tramoRepository;

    @Transactional(readOnly = true)
    public List<Tramo> obtenerTramosPorRuta(Long idRuta) {
        log.info("Obteniendo tramos de la ruta: {}", idRuta);
        return tramoRepository.findByIdRuta(idRuta);
    }

    @Transactional(readOnly = true)
    public Tramo obtenerTramoPorId(Long id) {
        log.info("Buscando tramo con ID: {}", id);
        return tramoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tramo no encontrado con ID: " + id));
    }

    @Transactional
    public Tramo asignarCamion(Long idTramo, AsignarCamionDTO dto) {
        log.info("Asignando camión {} al tramo {}", dto.getPatenteCamion(), idTramo);
        
        Tramo tramo = tramoRepository.findById(idTramo)
                .orElseThrow(() -> new RuntimeException("Tramo no encontrado con ID: " + idTramo));
        
        if (!"estimado".equals(tramo.getEstado())) {
            throw new RuntimeException("El tramo debe estar en estado 'estimado' para asignar camión");
        }
        
        tramo.setPatenteCamion(dto.getPatenteCamion());
        tramo.setEstado("asignado");
        
        Tramo tramoActualizado = tramoRepository.save(tramo);
        log.info("Camión {} asignado al tramo {}", dto.getPatenteCamion(), idTramo);
        
        return tramoActualizado;
    }

    @Transactional
    public Tramo iniciarTramo(Long idTramo) {
        log.info("Iniciando tramo {}", idTramo);
        
        Tramo tramo = tramoRepository.findById(idTramo)
                .orElseThrow(() -> new RuntimeException("Tramo no encontrado con ID: " + idTramo));
        
        if (!"asignado".equals(tramo.getEstado())) {
            throw new RuntimeException("El tramo debe estar en estado 'asignado' para iniciarse");
        }
        
        tramo.setEstado("iniciado");
        tramo.setFechaInicioReal(LocalDateTime.now());
        
        Tramo tramoActualizado = tramoRepository.save(tramo);
        log.info("Tramo {} iniciado a las {}", idTramo, tramoActualizado.getFechaInicioReal());
        
        return tramoActualizado;
    }

    @Transactional
    public Tramo finalizarTramo(Long idTramo, FinalizarTramoDTO dto) {
        log.info("Finalizando tramo {}", idTramo);
        
        Tramo tramo = tramoRepository.findById(idTramo)
                .orElseThrow(() -> new RuntimeException("Tramo no encontrado con ID: " + idTramo));
        
        if (!"iniciado".equals(tramo.getEstado())) {
            throw new RuntimeException("El tramo debe estar en estado 'iniciado' para finalizarse");
        }
        
        tramo.setEstado("finalizado");
        tramo.setFechaFinReal(LocalDateTime.now());
        
        if (dto.getKmReal() != null) {
            tramo.setDistanciaKm(dto.getKmReal());
        }
        
        Tramo tramoActualizado = tramoRepository.save(tramo);
        log.info("Tramo {} finalizado a las {}", idTramo, tramoActualizado.getFechaFinReal());
        
        return tramoActualizado;
    }

    @Transactional(readOnly = true)
    public List<Tramo> obtenerTramosPorEstado(String estado) {
        log.info("Obteniendo tramos con estado: {}", estado);
        return tramoRepository.findByEstado(estado);
    }

    @Transactional(readOnly = true)
    public List<Tramo> obtenerTramosPorCamion(String patenteCamion) {
        log.info("Obteniendo tramos del camión: {}", patenteCamion);
        return tramoRepository.findByPatenteCamion(patenteCamion);
    }

    @Transactional(readOnly = true)
    public List<Tramo> obtenerTramosActivosPorCamion(String patenteCamion) {
        log.info("Obteniendo tramos activos del camión: {}", patenteCamion);
        return tramoRepository.findTramosActivosPorCamion(patenteCamion);
    }
}
