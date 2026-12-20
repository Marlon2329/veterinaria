package com.uisrael.veterinaria.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.veterinaria.infraestructura.persistencia.jpa.PropietarioEntity;

public interface IPropietarioJpaRepositorio extends JpaRepository<PropietarioEntity, Integer> {
}
