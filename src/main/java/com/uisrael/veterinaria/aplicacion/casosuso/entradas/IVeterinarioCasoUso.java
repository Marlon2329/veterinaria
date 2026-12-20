package com.uisrael.veterinaria.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.veterinaria.dominio.entidades.Veterinario;

public interface IVeterinarioCasoUso {
	Veterinario guardar(Veterinario veterinario);
	Veterinario buscarPorId(int idVeterinario);
	List<Veterinario> listarVeterinarios();
	void eliminar(int idVeterinario);
}
