package com.uisrael.veterinaria.infraestructura.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.veterinaria.dominio.entidades.Producto;
import com.uisrael.veterinaria.infraestructura.persistencia.jpa.ProductoEntity;

@Mapper(componentModel = "spring")
public interface IProductoEntityPojoMapper {
	Producto toDomino(ProductoEntity entity);
	ProductoEntity toEntity(Producto productoPojo);
}
