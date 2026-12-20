package com.uisrael.veterinaria.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.veterinaria.dominio.entidades.Consulta;

public interface IConsultaCasoUso {
	Consulta guardar(Consulta consulta);
	Consulta buscarPorId(int idConsulta);
	List<Consulta> listarConsultas();
	void eliminar(int idConsulta);
}
