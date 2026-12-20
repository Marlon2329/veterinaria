package com.uisrael.veterinaria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.veterinaria.dominio.entidades.DetalleFactura;
import com.uisrael.veterinaria.presentacion.dto.DetalleFacturaRequestDTO;
import com.uisrael.veterinaria.presentacion.dto.DetalleFacturaResponseDTO;

@Mapper(componentModel = "spring")
public interface IDetalleFacturaPojoDtoMapper {
	DetalleFactura toDominio(DetalleFacturaRequestDTO dto);
	DetalleFacturaResponseDTO toResponseDto(DetalleFactura detalleFactura);
}
