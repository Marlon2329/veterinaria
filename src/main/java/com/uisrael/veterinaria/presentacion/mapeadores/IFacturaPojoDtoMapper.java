package com.uisrael.veterinaria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.veterinaria.dominio.entidades.Factura;
import com.uisrael.veterinaria.presentacion.dto.FacturaRequestDTO;
import com.uisrael.veterinaria.presentacion.dto.FacturaResponseDTO;

@Mapper(componentModel = "spring")
public interface IFacturaPojoDtoMapper {
	Factura toDominio(FacturaRequestDTO dto);
	FacturaResponseDTO toResponseDto(Factura factura);
}
