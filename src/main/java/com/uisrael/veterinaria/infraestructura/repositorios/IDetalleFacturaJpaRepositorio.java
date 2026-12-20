package com.uisrael.veterinaria.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.veterinaria.infraestructura.persistencia.jpa.DetalleFacturaEntity;

public interface IDetalleFacturaJpaRepositorio extends JpaRepository<DetalleFacturaEntity, Integer> {
}
