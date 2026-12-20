package com.uisrael.veterinaria.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.veterinaria.aplicacion.casosuso.entradas.IProductoCasoUso;
import com.uisrael.veterinaria.dominio.entidades.Producto;
import com.uisrael.veterinaria.dominio.repositorio.IProductoRepositorio;

public class ProductoCasoUsoImpl implements IProductoCasoUso {
	private final IProductoRepositorio repositorio;

	public ProductoCasoUsoImpl(IProductoRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Producto guardar(Producto producto) {
		return repositorio.guardar(producto);
	}

	@Override
	public Producto buscarPorId(int idProducto) {
		return repositorio.buscarPorId(idProducto).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
	}

	@Override
	public List<Producto> listarProductos() {
		return repositorio.listarProductos();
	}

	@Override
	public void eliminar(int idProducto) {
		repositorio.eliminar(idProducto);
	}
}
