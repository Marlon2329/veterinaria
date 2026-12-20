package com.uisrael.veterinaria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.veterinaria.dominio.entidades.Propietario;
import com.uisrael.veterinaria.presentacion.dto.PropietarioRequestDTO;
import com.uisrael.veterinaria.presentacion.dto.PropietarioResponseDTO;

@Mapper(componentModel = "spring")
public interface IPropietarioPojoDtoMapper {
	Propietario toDominio(PropietarioRequestDTO dto);
	PropietarioResponseDTO toResponseDto(Propietario propietario);
}
