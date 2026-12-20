package com.uisrael.veterinaria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.veterinaria.aplicacion.casosuso.entradas.IPropietarioCasoUso;
import com.uisrael.veterinaria.dominio.entidades.Propietario;
import com.uisrael.veterinaria.dominio.repositorio.IPropietarioRepositorio;

public class PropietarioCasoUsoImpl implements IPropietarioCasoUso {
	private final IPropietarioRepositorio repositorio;

	public PropietarioCasoUsoImpl(IPropietarioRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Propietario guardar(Propietario propietario) {
		return repositorio.guardar(propietario);
	}

	@Override
	public Propietario buscarPorId(int idPropietario) {
		return repositorio.buscarPorId(idPropietario).orElseThrow(() -> new RuntimeException("Propietario no encontrado"));
	}

	@Override
	public List<Propietario> listarPropietarios() {
		return repositorio.listarPropietarios();
	}

	@Override
	public void eliminar(int idPropietario) {
		repositorio.eliminar(idPropietario);
	}
}
