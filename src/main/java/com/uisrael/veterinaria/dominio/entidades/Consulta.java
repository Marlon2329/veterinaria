package com.uisrael.veterinaria.dominio.entidades;

import java.time.LocalDateTime;

public class Consulta {
	private int idConsulta;
	private int idCita;
	private LocalDateTime fechaConsulta;
	private String diagnostico;
	private String tratamiento;
	private String observaciones;

	public Consulta() {
	}

	public int getIdConsulta() {
		return idConsulta;
	}

	public void setIdConsulta(int idConsulta) {
		this.idConsulta = idConsulta;
	}

	public int getIdCita() {
		return idCita;
	}

	public void setIdCita(int idCita) {
		this.idCita = idCita;
	}

	public LocalDateTime getFechaConsulta() {
		return fechaConsulta;
	}

	public void setFechaConsulta(LocalDateTime fechaConsulta) {
		this.fechaConsulta = fechaConsulta;
	}

	public String getDiagnostico() {
		return diagnostico;
	}

	public void setDiagnostico(String diagnostico) {
		this.diagnostico = diagnostico;
	}

	public String getTratamiento() {
		return tratamiento;
	}

	public void setTratamiento(String tratamiento) {
		this.tratamiento = tratamiento;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	@Override
	public String toString() {
		return "Consulta [" + "idConsulta=" + idConsulta + ", " + "idCita=" + idCita + ", " + "fechaConsulta=" + fechaConsulta + ", " + "diagnostico=" + diagnostico + ", " + "tratamiento=" + tratamiento + ", " + "observaciones=" + observaciones + "]";
	}
}
