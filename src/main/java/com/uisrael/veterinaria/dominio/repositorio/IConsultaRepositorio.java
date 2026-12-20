package com.uisrael.veterinaria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.veterinaria.dominio.entidades.Consulta;

public interface IConsultaRepositorio {
	Consulta guardar(Consulta consulta);
	Optional<Consulta> buscarPorId(int idConsulta);
	List<Consulta> listarConsultas();
	void eliminar(int idConsulta);
}
