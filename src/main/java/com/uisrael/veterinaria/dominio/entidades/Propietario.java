package com.uisrael.veterinaria.dominio.entidades;


public class Propietario {
	private int idPropietario;
	private String cedula;
	private String nombres;
	private String apellidos;
	private String telefono;
	private String correo;
	private String direccion;

	public Propietario() {
	}

	public int getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(int idPropietario) {
		this.idPropietario = idPropietario;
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

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	@Override
	public String toString() {
		return "Propietario [" + "idPropietario=" + idPropietario + ", " + "cedula=" + cedula + ", " + "nombres=" + nombres + ", " + "apellidos=" + apellidos + ", " + "telefono=" + telefono + ", " + "correo=" + correo + ", " + "direccion=" + direccion + "]";
	}
}
