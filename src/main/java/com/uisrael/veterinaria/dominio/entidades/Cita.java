package com.uisrael.veterinaria.dominio.entidades;

import java.time.LocalDateTime;

public class Cita {
	private int idCita;
	private LocalDateTime fechaHora;
	private String motivo;
	private String estado;
	private int idMascota;
	private int idVeterinario;
	private int idServicio;

	public Cita() {
	}

	public int getIdCita() {
		return idCita;
	}

	public void setIdCita(int idCita) {
		this.idCita = idCita;
	}

	public LocalDateTime getFechaHora() {
		return fechaHora;
	}

	public void setFechaHora(LocalDateTime fechaHora) {
		this.fechaHora = fechaHora;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public int getIdMascota() {
		return idMascota;
	}

	public void setIdMascota(int idMascota) {
		this.idMascota = idMascota;
	}

	public int getIdVeterinario() {
		return idVeterinario;
	}

	public void setIdVeterinario(int idVeterinario) {
		this.idVeterinario = idVeterinario;
	}

	public int getIdServicio() {
		return idServicio;
	}

	public void setIdServicio(int idServicio) {
		this.idServicio = idServicio;
	}

	@Override
	public String toString() {
		return "Cita [" + "idCita=" + idCita + ", " + "fechaHora=" + fechaHora + ", " + "motivo=" + motivo + ", " + "estado=" + estado + ", " + "idMascota=" + idMascota + ", " + "idVeterinario=" + idVeterinario + ", " + "idServicio=" + idServicio + "]";
	}
}
