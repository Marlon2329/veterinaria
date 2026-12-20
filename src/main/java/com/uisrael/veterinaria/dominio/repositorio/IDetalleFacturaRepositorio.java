package com.uisrael.veterinaria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.veterinaria.dominio.entidades.DetalleFactura;

public interface IDetalleFacturaRepositorio {
	DetalleFactura guardar(DetalleFactura detalleFactura);
	Optional<DetalleFactura> buscarPorId(int idDetalle);
	List<DetalleFactura> listarDetallesFactura();
	void eliminar(int idDetalle);
}
