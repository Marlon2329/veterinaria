package com.uisrael.veterinaria.infraestructura.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.veterinaria.dominio.entidades.Veterinario;
import com.uisrael.veterinaria.infraestructura.persistencia.jpa.VeterinarioEntity;

@Mapper(componentModel = "spring")
public interface IVeterinarioEntityPojoMapper {
	Veterinario toDomino(VeterinarioEntity entity);
	VeterinarioEntity toEntity(Veterinario veterinarioPojo);
}
