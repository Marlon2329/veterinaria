package com.uisrael.veterinaria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.veterinaria.aplicacion.casosuso.entradas.IConsultaCasoUso;
import com.uisrael.veterinaria.dominio.entidades.Consulta;
import com.uisrael.veterinaria.dominio.repositorio.IConsultaRepositorio;

public class ConsultaCasoUsoImpl implements IConsultaCasoUso {
	private final IConsultaRepositorio repositorio;

	public ConsultaCasoUsoImpl(IConsultaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Consulta guardar(Consulta consulta) {
		return repositorio.guardar(consulta);
	}

	@Override
	public Consulta buscarPorId(int idConsulta) {
		return repositorio.buscarPorId(idConsulta).orElseThrow(() -> new RuntimeException("Consulta no encontrado"));
	}

	@Override
	public List<Consulta> listarConsultas() {
		return repositorio.listarConsultas();
	}

	@Override
	public void eliminar(int idConsulta) {
		repositorio.eliminar(idConsulta);
	}
}
