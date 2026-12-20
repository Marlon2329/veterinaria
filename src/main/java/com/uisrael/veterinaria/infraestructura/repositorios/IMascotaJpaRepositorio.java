package com.uisrael.veterinaria.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.veterinaria.infraestructura.persistencia.jpa.MascotaEntity;

public interface IMascotaJpaRepositorio extends JpaRepository<MascotaEntity, Integer> {
}
