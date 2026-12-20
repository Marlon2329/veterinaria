package com.uisrael.veterinaria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.veterinaria.dominio.entidades.Especie;

public interface IEspecieRepositorio {
	Especie guardar(Especie especie);
	Optional<Especie> buscarPorId(int idEspecie);
	List<Especie> listarEspecies();
	void eliminar(int idEspecie);
}
