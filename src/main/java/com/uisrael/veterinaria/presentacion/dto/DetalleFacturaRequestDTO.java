package com.uisrael.veterinaria.presentacion.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class DetalleFacturaRequestDTO {
	private int idDetalle;
	private int idFactura;
	private Integer idProducto;
	private Integer idServicio;
	private int cantidad;
	private BigDecimal precioUnitario;
	private BigDecimal subtotal;
}
