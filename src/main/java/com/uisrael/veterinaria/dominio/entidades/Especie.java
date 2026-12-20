package com.uisrael.veterinaria.dominio.entidades;


public class Especie {
	private int idEspecie;
	private String nombre;

	public Especie() {
	}

	public int getIdEspecie() {
		return idEspecie;
	}

	public void setIdEspecie(int idEspecie) {
		this.idEspecie = idEspecie;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return "Especie [" + "idEspecie=" + idEspecie + ", " + "nombre=" + nombre + "]";
	}
}
