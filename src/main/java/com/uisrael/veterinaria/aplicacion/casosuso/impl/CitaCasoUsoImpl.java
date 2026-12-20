package com.uisrael.veterinaria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.veterinaria.aplicacion.casosuso.entradas.ICitaCasoUso;
import com.uisrael.veterinaria.dominio.entidades.Cita;
import com.uisrael.veterinaria.dominio.repositorio.ICitaRepositorio;

public class CitaCasoUsoImpl implements ICitaCasoUso {
	private final ICitaRepositorio repositorio;

	public CitaCasoUsoImpl(ICitaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Cita guardar(Cita cita) {
		return repositorio.guardar(cita);
	}

	@Override
	public Cita buscarPorId(int idCita) {
		return repositorio.buscarPorId(idCita).orElseThrow(() -> new RuntimeException("Cita no encontrado"));
	}

	@Override
	public List<Cita> listarCitas() {
		return repositorio.listarCitas();
	}

	@Override
	public void eliminar(int idCita) {
		repositorio.eliminar(idCita);
	}
}
