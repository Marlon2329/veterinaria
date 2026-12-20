package com.uisrael.veterinaria.infraestructura.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.veterinaria.dominio.entidades.Especie;
import com.uisrael.veterinaria.infraestructura.persistencia.jpa.EspecieEntity;

@Mapper(componentModel = "spring")
public interface IEspecieEntityPojoMapper {
	Especie toDomino(EspecieEntity entity);
	EspecieEntity toEntity(Especie especiePojo);
}
