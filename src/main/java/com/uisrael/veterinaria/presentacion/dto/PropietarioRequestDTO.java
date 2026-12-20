package com.uisrael.veterinaria.presentacion.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PropietarioRequestDTO {
	private int idPropietario;
	@NotBlank
	private String cedula;
	@NotBlank
	private String nombres;
	@NotBlank
	private String apellidos;
	private String telefono;
	private String correo;
	private String direccion;
}
