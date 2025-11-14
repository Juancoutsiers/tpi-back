package com.tpi.backend.logistics.repository;

import com.tpi.backend.logistics.entity.Tramo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TramoRepository extends JpaRepository<Tramo, Long> {
    
    List<Tramo> findByIdRuta(Long idRuta);
    
    List<Tramo> findByEstado(String estado);
    
    List<Tramo> findByPatenteCamion(String patenteCamion);
    
    @Query("SELECT t FROM Tramo t WHERE t.patenteCamion = :patenteCamion AND t.estado IN ('asignado', 'iniciado')")
    List<Tramo> findTramosActivosPorCamion(@Param("patenteCamion") String patenteCamion);
}
