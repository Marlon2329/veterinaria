package com.uisrael.veterinaria.presentacion.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class FacturaRequestDTO {
	private int idFactura;
	private LocalDateTime fecha;
	private BigDecimal subtotal;
	private BigDecimal iva;
	private BigDecimal total;
	private int idPropietario;
}
