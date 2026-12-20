package com.uisrael.veterinaria.dominio.entidades;


public class Veterinario {
	private int idVeterinario;
	private String cedula;
	private String nombres;
	private String apellidos;
	private String especialidad;
	private String telefono;
	private String correo;
	private boolean activo;

	public Veterinario() {
	}

	public int getIdVeterinario() {
		return idVeterinario;
	}

	public void setIdVeterinario(int idVeterinario) {
		this.idVeterinario = idVeterinario;
	}

	public String getCedula() {
		return cedula;
	}

	public void setCedula(String cedula) {
		this.cedula = cedula;
	}

	public String getNombres() {
		return nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public boolean isActivo() {
		return activo;
	}

	public void setActivo(boolean activo) {
		this.activo = activo;
	}

	@Override
	public String toString() {
		return "Veterinario [" + "idVeterinario=" + idVeterinario + ", " + "cedula=" + cedula + ", " + "nombres=" + nombres + ", " + "apellidos=" + apellidos + ", " + "especialidad=" + especialidad + ", " + "telefono=" + telefono + ", " + "correo=" + correo + ", " + "activo=" + activo + "]";
	}
}
