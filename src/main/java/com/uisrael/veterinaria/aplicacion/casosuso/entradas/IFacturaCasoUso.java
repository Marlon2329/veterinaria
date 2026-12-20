package com.uisrael.veterinaria.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.veterinaria.dominio.entidades.Factura;

public interface IFacturaCasoUso {
	Factura guardar(Factura factura);
	Factura buscarPorId(int idFactura);
	List<Factura> listarFacturas();
	void eliminar(int idFactura);
}
