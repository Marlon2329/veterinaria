package com.uisrael.veterinaria.presentacion.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EspecieRequestDTO {
	private int idEspecie;
	@NotBlank
	private String nombre;
}
