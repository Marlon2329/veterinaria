package com.uisrael.veterinaria.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.veterinaria.infraestructura.persistencia.jpa.ConsultaEntity;

public interface IConsultaJpaRepositorio extends JpaRepository<ConsultaEntity, Integer> {
}
