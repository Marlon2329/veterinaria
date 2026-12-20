package com.uisrael.veterinaria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.veterinaria.dominio.entidades.Mascota;
import com.uisrael.veterinaria.presentacion.dto.MascotaRequestDTO;
import com.uisrael.veterinaria.presentacion.dto.MascotaResponseDTO;

@Mapper(componentModel = "spring")
public interface IMascotaPojoDtoMapper {
	Mascota toDominio(MascotaRequestDTO dto);
	MascotaResponseDTO toResponseDto(Mascota mascota);
}
