package com.uisrael.veterinaria.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.veterinaria.infraestructura.persistencia.jpa.VeterinarioEntity;

public interface IVeterinarioJpaRepositorio extends JpaRepository<VeterinarioEntity, Integer> {
}
