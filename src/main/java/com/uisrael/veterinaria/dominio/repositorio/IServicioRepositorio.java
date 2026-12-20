package com.uisrael.veterinaria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.veterinaria.dominio.entidades.Servicio;

public interface IServicioRepositorio {
	Servicio guardar(Servicio servicio);
	Optional<Servicio> buscarPorId(int idServicio);
	List<Servicio> listarServicios();
	void eliminar(int idServicio);
}
