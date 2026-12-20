package com.uisrael.veterinaria.infraestructura.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.veterinaria.dominio.entidades.Factura;
import com.uisrael.veterinaria.infraestructura.persistencia.jpa.FacturaEntity;

@Mapper(componentModel = "spring")
public interface IFacturaEntityPojoMapper {
	Factura toDomino(FacturaEntity entity);
	FacturaEntity toEntity(Factura facturaPojo);
}
