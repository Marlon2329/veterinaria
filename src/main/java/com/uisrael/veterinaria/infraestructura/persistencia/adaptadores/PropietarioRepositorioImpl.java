package com.uisrael.veterinaria.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.veterinaria.dominio.entidades.Propietario;
import com.uisrael.veterinaria.dominio.repositorio.IPropietarioRepositorio;
import com.uisrael.veterinaria.infraestructura.mapeadores.IPropietarioEntityPojoMapper;
import com.uisrael.veterinaria.infraestructura.persistencia.jpa.PropietarioEntity;
import com.uisrael.veterinaria.infraestructura.repositorios.IPropietarioJpaRepositorio;

public class PropietarioRepositorioImpl implements IPropietarioRepositorio {
	private final IPropietarioJpaRepositorio jpaRepositorio;
	private final IPropietarioEntityPojoMapper entityMapper;

	public PropietarioRepositorioImpl(IPropietarioJpaRepositorio jpaRepositorio, IPropietarioEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Propietario guardar(Propietario propietario) {
		PropietarioEntity guardado = jpaRepositorio.save(entityMapper.toEntity(propietario));
		return entityMapper.toDomino(guardado);
	}

	@Override
	public Optional<Propietario> buscarPorId(int idPropietario) {
		return jpaRepositorio.findById(idPropietario).map(entityMapper::toDomino);
	}

	@Override
	public List<Propietario> listarPropietarios() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDomino).toList();
	}

	@Override
	public void eliminar(int idPropietario) {
		jpaRepositorio.deleteById(idPropietario);
	}
}
