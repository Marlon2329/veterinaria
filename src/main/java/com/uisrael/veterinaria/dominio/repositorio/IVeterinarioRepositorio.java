package com.uisrael.veterinaria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.veterinaria.dominio.entidades.Veterinario;

public interface IVeterinarioRepositorio {
	Veterinario guardar(Veterinario veterinario);
	Optional<Veterinario> buscarPorId(int idVeterinario);
	List<Veterinario> listarVeterinarios();
	void eliminar(int idVeterinario);
}
