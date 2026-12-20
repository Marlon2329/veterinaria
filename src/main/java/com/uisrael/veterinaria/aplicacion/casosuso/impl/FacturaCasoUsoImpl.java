package com.uisrael.veterinaria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.veterinaria.aplicacion.casosuso.entradas.IFacturaCasoUso;
import com.uisrael.veterinaria.dominio.entidades.Factura;
import com.uisrael.veterinaria.dominio.repositorio.IFacturaRepositorio;

public class FacturaCasoUsoImpl implements IFacturaCasoUso {
	private final IFacturaRepositorio repositorio;

	public FacturaCasoUsoImpl(IFacturaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Factura guardar(Factura factura) {
		return repositorio.guardar(factura);
	}

	@Override
	public Factura buscarPorId(int idFactura) {
		return repositorio.buscarPorId(idFactura).orElseThrow(() -> new RuntimeException("Factura no encontrado"));
	}

	@Override
	public List<Factura> listarFacturas() {
		return repositorio.listarFacturas();
	}

	@Override
	public void eliminar(int idFactura) {
		repositorio.eliminar(idFactura);
	}
}
