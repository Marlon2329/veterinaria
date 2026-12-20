package com.uisrael.veterinaria.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.veterinaria.dominio.entidades.Producto;
import com.uisrael.veterinaria.dominio.repositorio.IProductoRepositorio;
import com.uisrael.veterinaria.infraestructura.mapeadores.IProductoEntityPojoMapper;
import com.uisrael.veterinaria.infraestructura.persistencia.jpa.ProductoEntity;
import com.uisrael.veterinaria.infraestructura.repositorios.IProductoJpaRepositorio;

public class ProductoRepositorioImpl implements IProductoRepositorio {
	private final IProductoJpaRepositorio jpaRepositorio;
	private final IProductoEntityPojoMapper entityMapper;

	public ProductoRepositorioImpl(IProductoJpaRepositorio jpaRepositorio, IProductoEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Producto guardar(Producto producto) {
		ProductoEntity guardado = jpaRepositorio.save(entityMapper.toEntity(producto));
		return entityMapper.toDomino(guardado);
	}

	@Override
	public Optional<Producto> buscarPorId(int idProducto) {
		return jpaRepositorio.findById(idProducto).map(entityMapper::toDomino);
	}

	@Override
	public List<Producto> listarProductos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDomino).toList();
	}

	@Override
	public void eliminar(int idProducto) {
		jpaRepositorio.deleteById(idProducto);
	}
}
