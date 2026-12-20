package com.uisrael.veterinaria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.veterinaria.dominio.entidades.Cita;

public interface ICitaRepositorio {
	Cita guardar(Cita cita);
	Optional<Cita> buscarPorId(int idCita);
	List<Cita> listarCitas();
	void eliminar(int idCita);
}
