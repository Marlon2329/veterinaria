package com.uisrael.veterinaria.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.veterinaria.infraestructura.persistencia.jpa.ServicioEntity;

public interface IServicioJpaRepositorio extends JpaRepository<ServicioEntity, Integer> {
}
