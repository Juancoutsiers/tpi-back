package com.tpi.backend.management.repository;

import com.tpi.backend.management.entity.Tarifa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TarifaRepository extends JpaRepository<Tarifa, Long> {
    
    @Query("SELECT t FROM Tarifa t WHERE :peso >= t.rangoPesoMin AND :peso <= t.rangoPesoMax " +
           "AND :volumen >= t.rangoVolumenMin AND :volumen <= t.rangoVolumenMax")
    Optional<Tarifa> findByPesoAndVolumen(@Param("peso") Double peso, @Param("volumen") Double volumen);
}
