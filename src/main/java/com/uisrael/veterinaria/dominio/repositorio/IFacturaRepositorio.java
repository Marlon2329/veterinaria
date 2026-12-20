package com.uisrael.veterinaria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.veterinaria.dominio.entidades.Factura;

public interface IFacturaRepositorio {
	Factura guardar(Factura factura);
	Optional<Factura> buscarPorId(int idFactura);
	List<Factura> listarFacturas();
	void eliminar(int idFactura);
}
