package com.uisrael.veterinaria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.veterinaria.dominio.entidades.Especie;
import com.uisrael.veterinaria.presentacion.dto.EspecieRequestDTO;
import com.uisrael.veterinaria.presentacion.dto.EspecieResponseDTO;

@Mapper(componentModel = "spring")
public interface IEspeciePojoDtoMapper {
	Especie toDominio(EspecieRequestDTO dto);
	EspecieResponseDTO toResponseDto(Especie especie);
}
