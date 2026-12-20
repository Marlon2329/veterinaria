package com.uisrael.veterinaria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.veterinaria.dominio.entidades.Veterinario;
import com.uisrael.veterinaria.presentacion.dto.VeterinarioRequestDTO;
import com.uisrael.veterinaria.presentacion.dto.VeterinarioResponseDTO;

@Mapper(componentModel = "spring")
public interface IVeterinarioPojoDtoMapper {
	Veterinario toDominio(VeterinarioRequestDTO dto);
	VeterinarioResponseDTO toResponseDto(Veterinario veterinario);
}
