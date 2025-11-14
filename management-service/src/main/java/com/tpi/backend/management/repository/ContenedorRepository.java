package com.tpi.backend.management.repository;

import com.tpi.backend.management.entity.Contenedor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContenedorRepository extends JpaRepository<Contenedor, Long> {
    Optional<Contenedor> findByCodigoIdentificacion(String codigoIdentificacion);
    List<Contenedor> findByIdCliente(Long idCliente);
    boolean existsByCodigoIdentificacion(String codigoIdentificacion);
}
