package com.uisrael.veterinaria.infraestructura.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.veterinaria.dominio.entidades.Servicio;
import com.uisrael.veterinaria.infraestructura.persistencia.jpa.ServicioEntity;

@Mapper(componentModel = "spring")
public interface IServicioEntityPojoMapper {
	Servicio toDomino(ServicioEntity entity);
	ServicioEntity toEntity(Servicio servicioPojo);
}
