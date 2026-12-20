package com.uisrael.veterinaria.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.veterinaria.dominio.entidades.Servicio;

public interface IServicioCasoUso {
	Servicio guardar(Servicio servicio);
	Servicio buscarPorId(int idServicio);
	List<Servicio> listarServicios();
	void eliminar(int idServicio);
}
