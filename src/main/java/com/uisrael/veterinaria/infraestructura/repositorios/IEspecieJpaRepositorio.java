package com.uisrael.veterinaria.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.veterinaria.infraestructura.persistencia.jpa.EspecieEntity;

public interface IEspecieJpaRepositorio extends JpaRepository<EspecieEntity, Integer> {
}
