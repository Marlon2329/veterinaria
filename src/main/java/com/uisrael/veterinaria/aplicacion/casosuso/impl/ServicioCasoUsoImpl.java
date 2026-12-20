package com.uisrael.veterinaria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.veterinaria.aplicacion.casosuso.entradas.IServicioCasoUso;
import com.uisrael.veterinaria.dominio.entidades.Servicio;
import com.uisrael.veterinaria.dominio.repositorio.IServicioRepositorio;

public class ServicioCasoUsoImpl implements IServicioCasoUso {
	private final IServicioRepositorio repositorio;

	public ServicioCasoUsoImpl(IServicioRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Servicio guardar(Servicio servicio) {
		return repositorio.guardar(servicio);
	}

	@Override
	public Servicio buscarPorId(int idServicio) {
		return repositorio.buscarPorId(idServicio).orElseThrow(() -> new RuntimeException("Servicio no encontrado"));
	}

	@Override
	public List<Servicio> listarServicios() {
		return repositorio.listarServicios();
	}

	@Override
	public void eliminar(int idServicio) {
		repositorio.eliminar(idServicio);
	}
}
