package com.uisrael.veterinaria.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Factura {
	private int idFactura;
	private LocalDateTime fecha;
	private BigDecimal subtotal;
	private BigDecimal iva;
	private BigDecimal total;
	private int idPropietario;

	public Factura() {
	}

	public int getIdFactura() {
		return idFactura;
	}

	public void setIdFactura(int idFactura) {
		this.idFactura = idFactura;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	public BigDecimal getSubtotal() {
		return subtotal;
	}

	public void setSubtotal(BigDecimal subtotal) {
		this.subtotal = subtotal;
	}

	public BigDecimal getIva() {
		return iva;
	}

	public void setIva(BigDecimal iva) {
		this.iva = iva;
	}

	public BigDecimal getTotal() {
		return total;
	}

	public void setTotal(BigDecimal total) {
		this.total = total;
	}

	public int getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(int idPropietario) {
		this.idPropietario = idPropietario;
	}

	@Override
	public String toString() {
		return "Factura [" + "idFactura=" + idFactura + ", " + "fecha=" + fecha + ", " + "subtotal=" + subtotal + ", " + "iva=" + iva + ", " + "total=" + total + ", " + "idPropietario=" + idPropietario + "]";
	}
}
