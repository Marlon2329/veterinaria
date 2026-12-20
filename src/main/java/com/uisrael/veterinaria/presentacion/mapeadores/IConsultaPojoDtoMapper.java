package com.uisrael.veterinaria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.veterinaria.dominio.entidades.Consulta;
import com.uisrael.veterinaria.presentacion.dto.ConsultaRequestDTO;
import com.uisrael.veterinaria.presentacion.dto.ConsultaResponseDTO;

@Mapper(componentModel = "spring")
public interface IConsultaPojoDtoMapper {
	Consulta toDominio(ConsultaRequestDTO dto);
	ConsultaResponseDTO toResponseDto(Consulta consulta);
}
