package com.uisrael.veterinaria.presentacion.dto;

import java.time.LocalDateTime;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ConsultaRequestDTO {
	private int idConsulta;
	private int idCita;
	private LocalDateTime fechaConsulta;
	@NotBlank
	private String diagnostico;
	private String tratamiento;
	private String observaciones;
}
