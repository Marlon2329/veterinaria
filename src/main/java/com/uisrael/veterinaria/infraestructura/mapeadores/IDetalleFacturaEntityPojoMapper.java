package com.uisrael.veterinaria.infraestructura.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.veterinaria.dominio.entidades.DetalleFactura;
import com.uisrael.veterinaria.infraestructura.persistencia.jpa.DetalleFacturaEntity;

@Mapper(componentModel = "spring")
public interface IDetalleFacturaEntityPojoMapper {
	DetalleFactura toDomino(DetalleFacturaEntity entity);
	DetalleFacturaEntity toEntity(DetalleFactura detalleFacturaPojo);
}
