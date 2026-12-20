package com.uisrael.veterinaria.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.veterinaria.dominio.entidades.Propietario;

public interface IPropietarioCasoUso {
	Propietario guardar(Propietario propietario);
	Propietario buscarPorId(int idPropietario);
	List<Propietario> listarPropietarios();
	void eliminar(int idPropietario);
}
