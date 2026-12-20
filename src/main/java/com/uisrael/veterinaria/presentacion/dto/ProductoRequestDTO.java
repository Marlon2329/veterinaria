package com.uisrael.veterinaria.presentacion.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProductoRequestDTO {
	private int idProducto;
	@NotBlank
	private String nombre;
	private String descripcion;
	private BigDecimal precio;
	private int stock;
}
