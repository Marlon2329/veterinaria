package com.uisrael.veterinaria.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.veterinaria.dominio.entidades.Servicio;
import com.uisrael.veterinaria.dominio.repositorio.IServicioRepositorio;
import com.uisrael.veterinaria.infraestructura.mapeadores.IServicioEntityPojoMapper;
import com.uisrael.veterinaria.infraestructura.persistencia.jpa.ServicioEntity;
import com.uisrael.veterinaria.infraestructura.repositorios.IServicioJpaRepositorio;

public class ServicioRepositorioImpl implements IServicioRepositorio {
	private final IServicioJpaRepositorio jpaRepositorio;
	private final IServicioEntityPojoMapper entityMapper;

	public ServicioRepositorioImpl(IServicioJpaRepositorio jpaRepositorio, IServicioEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Servicio guardar(Servicio servicio) {
		ServicioEntity guardado = jpaRepositorio.save(entityMapper.toEntity(servicio));
		return entityMapper.toDomino(guardado);
	}

	@Override
	public Optional<Servicio> buscarPorId(int idServicio) {
		return jpaRepositorio.findById(idServicio).map(entityMapper::toDomino);
	}

	@Override
	public List<Servicio> listarServicios() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDomino).toList();
	}

	@Override
	public void eliminar(int idServicio) {
		jpaRepositorio.deleteById(idServicio);
	}
}
