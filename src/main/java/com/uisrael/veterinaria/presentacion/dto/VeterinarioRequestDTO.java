package com.uisrael.veterinaria.presentacion.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class VeterinarioRequestDTO {
	private int idVeterinario;
	@NotBlank
	private String cedula;
	@NotBlank
	private String nombres;
	@NotBlank
	private String apellidos;
	private String especialidad;
	private String telefono;
	private String correo;
	private boolean activo;
}
