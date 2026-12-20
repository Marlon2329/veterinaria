package com.uisrael.veterinaria.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.veterinaria.dominio.entidades.DetalleFactura;
import com.uisrael.veterinaria.dominio.repositorio.IDetalleFacturaRepositorio;
import com.uisrael.veterinaria.infraestructura.mapeadores.IDetalleFacturaEntityPojoMapper;
import com.uisrael.veterinaria.infraestructura.persistencia.jpa.DetalleFacturaEntity;
import com.uisrael.veterinaria.infraestructura.repositorios.IDetalleFacturaJpaRepositorio;

public class DetalleFacturaRepositorioImpl implements IDetalleFacturaRepositorio {
	private final IDetalleFacturaJpaRepositorio jpaRepositorio;
	private final IDetalleFacturaEntityPojoMapper entityMapper;

	public DetalleFacturaRepositorioImpl(IDetalleFacturaJpaRepositorio jpaRepositorio, IDetalleFacturaEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public DetalleFactura guardar(DetalleFactura detalleFactura) {
		DetalleFacturaEntity guardado = jpaRepositorio.save(entityMapper.toEntity(detalleFactura));
		return entityMapper.toDomino(guardado);
	}

	@Override
	public Optional<DetalleFactura> buscarPorId(int idDetalle) {
		return jpaRepositorio.findById(idDetalle).map(entityMapper::toDomino);
	}

	@Override
	public List<DetalleFactura> listarDetallesFactura() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDomino).toList();
	}

	@Override
	public void eliminar(int idDetalle) {
		jpaRepositorio.deleteById(idDetalle);
	}
}
