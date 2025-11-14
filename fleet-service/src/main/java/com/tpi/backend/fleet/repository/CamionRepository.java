package com.tpi.backend.fleet.repository;

import com.tpi.backend.fleet.entity.Camion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CamionRepository extends JpaRepository<Camion, Long> {
    
    Optional<Camion> findByPatente(String patente);
    
    List<Camion> findByDisponible(Boolean disponible);
    
    @Query("SELECT c FROM Camion c WHERE c.disponible = true " +
           "AND c.capacidadPeso >= :peso AND c.capacidadVolumen >= :volumen")
    List<Camion> findDisponiblesConCapacidad(@Param("peso") Double peso, @Param("volumen") Double volumen);
    
    boolean existsByPatente(String patente);
}
