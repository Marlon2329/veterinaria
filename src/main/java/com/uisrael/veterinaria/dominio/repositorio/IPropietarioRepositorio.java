package com.uisrael.veterinaria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.veterinaria.dominio.entidades.Propietario;

public interface IPropietarioRepositorio {
	Propietario guardar(Propietario propietario);
	Optional<Propietario> buscarPorId(int idPropietario);
	List<Propietario> listarPropietarios();
	void eliminar(int idPropietario);
}
