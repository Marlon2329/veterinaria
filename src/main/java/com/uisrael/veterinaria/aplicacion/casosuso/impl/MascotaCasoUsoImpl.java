package com.uisrael.veterinaria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.veterinaria.aplicacion.casosuso.entradas.IMascotaCasoUso;
import com.uisrael.veterinaria.dominio.entidades.Mascota;
import com.uisrael.veterinaria.dominio.repositorio.IMascotaRepositorio;

public class MascotaCasoUsoImpl implements IMascotaCasoUso {
	private final IMascotaRepositorio repositorio;

	public MascotaCasoUsoImpl(IMascotaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Mascota guardar(Mascota mascota) {
		return repositorio.guardar(mascota);
	}

	@Override
	public Mascota buscarPorId(int idMascota) {
		return repositorio.buscarPorId(idMascota).orElseThrow(() -> new RuntimeException("Mascota no encontrado"));
	}

	@Override
	public List<Mascota> listarMascotas() {
		return repositorio.listarMascotas();
	}

	@Override
	public void eliminar(int idMascota) {
		repositorio.eliminar(idMascota);
	}
}
