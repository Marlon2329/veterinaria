package com.uisrael.veterinaria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.veterinaria.aplicacion.casosuso.entradas.IVeterinarioCasoUso;
import com.uisrael.veterinaria.dominio.entidades.Veterinario;
import com.uisrael.veterinaria.dominio.repositorio.IVeterinarioRepositorio;

public class VeterinarioCasoUsoImpl implements IVeterinarioCasoUso {
	private final IVeterinarioRepositorio repositorio;

	public VeterinarioCasoUsoImpl(IVeterinarioRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Veterinario guardar(Veterinario veterinario) {
		return repositorio.guardar(veterinario);
	}

	@Override
	public Veterinario buscarPorId(int idVeterinario) {
		return repositorio.buscarPorId(idVeterinario).orElseThrow(() -> new RuntimeException("Veterinario no encontrado"));
	}

	@Override
	public List<Veterinario> listarVeterinarios() {
		return repositorio.listarVeterinarios();
	}

	@Override
	public void eliminar(int idVeterinario) {
		repositorio.eliminar(idVeterinario);
	}
}
