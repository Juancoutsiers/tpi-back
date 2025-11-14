package com.tpi.backend.management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "contenedores")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Contenedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El código de identificación es obligatorio")
    @Column(nullable = false, unique = true, name = "codigo_identificacion")
    private String codigoIdentificacion;

    @NotNull(message = "El peso es obligatorio")
    @Positive(message = "El peso debe ser positivo")
    @Column(nullable = false)
    private Double peso;

    @NotNull(message = "El volumen es obligatorio")
    @Positive(message = "El volumen debe ser positivo")
    @Column(nullable = false)
    private Double volumen;

    @NotNull(message = "El cliente es obligatorio")
    @Column(nullable = false, name = "id_cliente")
    private Long idCliente;
}
