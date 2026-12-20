package com.uisrael.veterinaria.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.veterinaria.dominio.entidades.Cita;

public interface ICitaCasoUso {
	Cita guardar(Cita cita);
	Cita buscarPorId(int idCita);
	List<Cita> listarCitas();
	void eliminar(int idCita);
}
