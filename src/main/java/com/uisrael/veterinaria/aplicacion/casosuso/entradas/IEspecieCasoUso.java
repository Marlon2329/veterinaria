package com.uisrael.veterinaria.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.veterinaria.dominio.entidades.Especie;

public interface IEspecieCasoUso {
	Especie guardar(Especie especie);
	Especie buscarPorId(int idEspecie);
	List<Especie> listarEspecies();
	void eliminar(int idEspecie);
}
