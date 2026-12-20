package com.uisrael.veterinaria.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.veterinaria.dominio.entidades.DetalleFactura;

public interface IDetalleFacturaCasoUso {
	DetalleFactura guardar(DetalleFactura detalleFactura);
	DetalleFactura buscarPorId(int idDetalle);
	List<DetalleFactura> listarDetallesFactura();
	void eliminar(int idDetalle);
}
