package com.uisrael.veterinaria.infraestructura.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.veterinaria.dominio.entidades.Cita;
import com.uisrael.veterinaria.infraestructura.persistencia.jpa.CitaEntity;

@Mapper(componentModel = "spring")
public interface ICitaEntityPojoMapper {
	Cita toDomino(CitaEntity entity);
	CitaEntity toEntity(Cita citaPojo);
}
