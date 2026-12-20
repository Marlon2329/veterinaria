package com.uisrael.veterinaria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.veterinaria.dominio.entidades.Cita;
import com.uisrael.veterinaria.presentacion.dto.CitaRequestDTO;
import com.uisrael.veterinaria.presentacion.dto.CitaResponseDTO;

@Mapper(componentModel = "spring")
public interface ICitaPojoDtoMapper {
	Cita toDominio(CitaRequestDTO dto);
	CitaResponseDTO toResponseDto(Cita cita);
}
