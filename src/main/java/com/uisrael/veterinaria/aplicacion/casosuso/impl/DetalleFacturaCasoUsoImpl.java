package com.uisrael.veterinaria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.veterinaria.aplicacion.casosuso.entradas.IDetalleFacturaCasoUso;
import com.uisrael.veterinaria.dominio.entidades.DetalleFactura;
import com.uisrael.veterinaria.dominio.repositorio.IDetalleFacturaRepositorio;

public class DetalleFacturaCasoUsoImpl implements IDetalleFacturaCasoUso {
	private final IDetalleFacturaRepositorio repositorio;

	public DetalleFacturaCasoUsoImpl(IDetalleFacturaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public DetalleFactura guardar(DetalleFactura detalleFactura) {
		return repositorio.guardar(detalleFactura);
	}

	@Override
	public DetalleFactura buscarPorId(int idDetalle) {
		return repositorio.buscarPorId(idDetalle).orElseThrow(() -> new RuntimeException("DetalleFactura no encontrado"));
	}

	@Override
	public List<DetalleFactura> listarDetallesFactura() {
		return repositorio.listarDetallesFactura();
	}

	@Override
	public void eliminar(int idDetalle) {
		repositorio.eliminar(idDetalle);
	}
}
