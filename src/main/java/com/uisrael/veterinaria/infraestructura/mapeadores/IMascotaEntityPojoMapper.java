package com.uisrael.veterinaria.infraestructura.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.veterinaria.dominio.entidades.Mascota;
import com.uisrael.veterinaria.infraestructura.persistencia.jpa.MascotaEntity;

@Mapper(componentModel = "spring")
public interface IMascotaEntityPojoMapper {
	Mascota toDomino(MascotaEntity entity);
	MascotaEntity toEntity(Mascota mascotaPojo);
}
