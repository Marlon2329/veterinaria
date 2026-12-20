package com.uisrael.veterinaria.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.veterinaria.dominio.entidades.Mascota;

public interface IMascotaCasoUso {
	Mascota guardar(Mascota mascota);
	Mascota buscarPorId(int idMascota);
	List<Mascota> listarMascotas();
	void eliminar(int idMascota);
}
