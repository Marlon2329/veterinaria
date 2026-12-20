package com.uisrael.veterinaria.infraestructura.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.veterinaria.dominio.entidades.Propietario;
import com.uisrael.veterinaria.infraestructura.persistencia.jpa.PropietarioEntity;

@Mapper(componentModel = "spring")
public interface IPropietarioEntityPojoMapper {
	Propietario toDomino(PropietarioEntity entity);
	PropietarioEntity toEntity(Propietario propietarioPojo);
}
