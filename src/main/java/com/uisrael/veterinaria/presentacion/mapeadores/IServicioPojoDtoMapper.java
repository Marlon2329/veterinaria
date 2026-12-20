package com.uisrael.veterinaria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.veterinaria.dominio.entidades.Servicio;
import com.uisrael.veterinaria.presentacion.dto.ServicioRequestDTO;
import com.uisrael.veterinaria.presentacion.dto.ServicioResponseDTO;

@Mapper(componentModel = "spring")
public interface IServicioPojoDtoMapper {
	Servicio toDominio(ServicioRequestDTO dto);
	ServicioResponseDTO toResponseDto(Servicio servicio);
}
