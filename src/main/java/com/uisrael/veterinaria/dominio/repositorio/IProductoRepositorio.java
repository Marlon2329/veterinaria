package com.uisrael.veterinaria.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.veterinaria.dominio.entidades.Producto;

public interface IProductoRepositorio {
	Producto guardar(Producto producto);
	Optional<Producto> buscarPorId(int idProducto);
	List<Producto> listarProductos();
	void eliminar(int idProducto);
}
