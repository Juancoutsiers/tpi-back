package com.tpi.backend.logistics.repository;

import com.tpi.backend.logistics.entity.Solicitud;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SolicitudRepository extends JpaRepository<Solicitud, Long> {
    
    Optional<Solicitud> findByNumeroSeguimiento(String numeroSeguimiento);
    
    List<Solicitud> findByEstado(String estado);
    
    List<Solicitud> findByIdCliente(Long idCliente);
    
    boolean existsByNumeroSeguimiento(String numeroSeguimiento);
}
