package com.uisrael.veterinaria.presentacion.dto;

import java.time.LocalDateTime;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CitaRequestDTO {
	private int idCita;
	private LocalDateTime fechaHora;
	private String motivo;
	@NotBlank
	private String estado;
	private int idMascota;
	private int idVeterinario;
	private int idServicio;
}
