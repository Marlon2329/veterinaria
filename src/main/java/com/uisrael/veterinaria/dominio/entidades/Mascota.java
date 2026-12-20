package com.uisrael.veterinaria.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Mascota {
	private int idMascota;
	private String nombre;
	private String raza;
	private String sexo;
	private LocalDate fechaNacimiento;
	private BigDecimal pesoKg;
	private int idEspecie;
	private int idPropietario;

	public Mascota() {
	}

	public int getIdMascota() {
		return idMascota;
	}

	public void setIdMascota(int idMascota) {
		this.idMascota = idMascota;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getRaza() {
		return raza;
	}

	public void setRaza(String raza) {
		this.raza = raza;
	}

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public BigDecimal getPesoKg() {
		return pesoKg;
	}

	public void setPesoKg(BigDecimal pesoKg) {
		this.pesoKg = pesoKg;
	}

	public int getIdEspecie() {
		return idEspecie;
	}

	public void setIdEspecie(int idEspecie) {
		this.idEspecie = idEspecie;
	}

	public int getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(int idPropietario) {
		this.idPropietario = idPropietario;
	}

	@Override
	public String toString() {
		return "Mascota [" + "idMascota=" + idMascota + ", " + "nombre=" + nombre + ", " + "raza=" + raza + ", " + "sexo=" + sexo + ", " + "fechaNacimiento=" + fechaNacimiento + ", " + "pesoKg=" + pesoKg + ", " + "idEspecie=" + idEspecie + ", " + "idPropietario=" + idPropietario + "]";
	}
}
