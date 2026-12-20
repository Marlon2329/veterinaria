package com.uisrael.veterinaria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.veterinaria.dominio.entidades.Mascota;

public interface IMascotaRepositorio {
	Mascota guardar(Mascota mascota);
	Optional<Mascota> buscarPorId(int idMascota);
	List<Mascota> listarMascotas();
	void eliminar(int idMascota);
}
