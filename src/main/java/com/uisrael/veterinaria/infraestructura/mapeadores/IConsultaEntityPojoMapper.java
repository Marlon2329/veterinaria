package com.uisrael.veterinaria.infraestructura.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.veterinaria.dominio.entidades.Consulta;
import com.uisrael.veterinaria.infraestructura.persistencia.jpa.ConsultaEntity;

@Mapper(componentModel = "spring")
public interface IConsultaEntityPojoMapper {
	Consulta toDomino(ConsultaEntity entity);
	ConsultaEntity toEntity(Consulta consultaPojo);
}
