package com.uisrael.veterinaria.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.veterinaria.dominio.entidades.Factura;
import com.uisrael.veterinaria.dominio.repositorio.IFacturaRepositorio;
import com.uisrael.veterinaria.infraestructura.mapeadores.IFacturaEntityPojoMapper;
import com.uisrael.veterinaria.infraestructura.persistencia.jpa.FacturaEntity;
import com.uisrael.veterinaria.infraestructura.repositorios.IFacturaJpaRepositorio;

public class FacturaRepositorioImpl implements IFacturaRepositorio {
	private final IFacturaJpaRepositorio jpaRepositorio;
	private final IFacturaEntityPojoMapper entityMapper;

	public FacturaRepositorioImpl(IFacturaJpaRepositorio jpaRepositorio, IFacturaEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Factura guardar(Factura factura) {
		FacturaEntity guardado = jpaRepositorio.save(entityMapper.toEntity(factura));
		return entityMapper.toDomino(guardado);
	}

	@Override
	public Optional<Factura> buscarPorId(int idFactura) {
		return jpaRepositorio.findById(idFactura).map(entityMapper::toDomino);
	}

	@Override
	public List<Factura> listarFacturas() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDomino).toList();
	}

	@Override
	public void eliminar(int idFactura) {
		jpaRepositorio.deleteById(idFactura);
	}
}
