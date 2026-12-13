package com.uisrael.veterinaria.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "detalle_factura")
public class DetalleFacturaEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idDetalle;
	private int idFactura;
	private Integer idProducto;
	private Integer idServicio;
	private int cantidad;
	private BigDecimal precioUnitario;
	private BigDecimal subtotal;
}
