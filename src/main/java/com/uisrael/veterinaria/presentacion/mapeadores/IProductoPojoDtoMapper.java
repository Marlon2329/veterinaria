package com.uisrael.veterinaria.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.veterinaria.dominio.entidades.Producto;
import com.uisrael.veterinaria.presentacion.dto.ProductoRequestDTO;
import com.uisrael.veterinaria.presentacion.dto.ProductoResponseDTO;

@Mapper(componentModel = "spring")
public interface IProductoPojoDtoMapper {
	Producto toDominio(ProductoRequestDTO dto);
	ProductoResponseDTO toResponseDto(Producto producto);
}
