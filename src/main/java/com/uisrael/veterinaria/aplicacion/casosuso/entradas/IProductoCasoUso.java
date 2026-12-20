package com.uisrael.veterinaria.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.veterinaria.dominio.entidades.Producto;

public interface IProductoCasoUso {
	Producto guardar(Producto producto);
	Producto buscarPorId(int idProducto);
	List<Producto> listarProductos();
	void eliminar(int idProducto);
}
