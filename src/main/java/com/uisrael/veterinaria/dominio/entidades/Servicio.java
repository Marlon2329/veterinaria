package com.uisrael.veterinaria.dominio.entidades;

import java.math.BigDecimal;

public class Servicio {
	private int idServicio;
	private String nombre;
	private String descripcion;
	private BigDecimal precio;

	public Servicio() {
	}

	public int getIdServicio() {
		return idServicio;
	}

	public void setIdServicio(int idServicio) {
		this.idServicio = idServicio;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public BigDecimal getPrecio() {
		return precio;
	}

	public void setPrecio(BigDecimal precio) {
		this.precio = precio;
	}

	@Override
	public String toString() {
		return "Servicio [" + "idServicio=" + idServicio + ", " + "nombre=" + nombre + ", " + "descripcion=" + descripcion + ", " + "precio=" + precio + "]";
	}
}
