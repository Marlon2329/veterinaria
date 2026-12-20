package com.uisrael.veterinaria.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.veterinaria.infraestructura.persistencia.jpa.FacturaEntity;

public interface IFacturaJpaRepositorio extends JpaRepository<FacturaEntity, Integer> {
}
