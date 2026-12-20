package com.uisrael.veterinaria.presentacion.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class MascotaRequestDTO {
	private int idMascota;
	@NotBlank
	private String nombre;
	private String raza;
	@NotBlank
	private String sexo;
	private LocalDate fechaNacimiento;
	private BigDecimal pesoKg;
	private int idEspecie;
	private int idPropietario;
}
