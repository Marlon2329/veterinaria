package com.uisrael.veterinaria.presentacion.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ServicioRequestDTO {
	private int idServicio;
	@NotBlank
	private String nombre;
	private String descripcion;
	private BigDecimal precio;
}
