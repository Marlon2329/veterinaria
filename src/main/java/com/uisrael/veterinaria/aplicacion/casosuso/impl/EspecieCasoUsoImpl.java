package com.uisrael.veterinaria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.veterinaria.aplicacion.casosuso.entradas.IEspecieCasoUso;
import com.uisrael.veterinaria.dominio.entidades.Especie;
import com.uisrael.veterinaria.dominio.repositorio.IEspecieRepositorio;

public class EspecieCasoUsoImpl implements IEspecieCasoUso {
	private final IEspecieRepositorio repositorio;

	public EspecieCasoUsoImpl(IEspecieRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Especie guardar(Especie especie) {
		return repositorio.guardar(especie);
	}

	@Override
	public Especie buscarPorId(int idEspecie) {
		return repositorio.buscarPorId(idEspecie).orElseThrow(() -> new RuntimeException("Especie no encontrado"));
	}

	@Override
	public List<Especie> listarEspecies() {
		return repositorio.listarEspecies();
	}

	@Override
	public void eliminar(int idEspecie) {
		repositorio.eliminar(idEspecie);
	}
}
