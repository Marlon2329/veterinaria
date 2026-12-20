package com.uisrael.veterinaria.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.veterinaria.dominio.entidades.Especie;
import com.uisrael.veterinaria.dominio.repositorio.IEspecieRepositorio;
import com.uisrael.veterinaria.infraestructura.mapeadores.IEspecieEntityPojoMapper;
import com.uisrael.veterinaria.infraestructura.persistencia.jpa.EspecieEntity;
import com.uisrael.veterinaria.infraestructura.repositorios.IEspecieJpaRepositorio;

public class EspecieRepositorioImpl implements IEspecieRepositorio {
	private final IEspecieJpaRepositorio jpaRepositorio;
	private final IEspecieEntityPojoMapper entityMapper;

	public EspecieRepositorioImpl(IEspecieJpaRepositorio jpaRepositorio, IEspecieEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Especie guardar(Especie especie) {
		EspecieEntity guardado = jpaRepositorio.save(entityMapper.toEntity(especie));
		return entityMapper.toDomino(guardado);
	}

	@Override
	public Optional<Especie> buscarPorId(int idEspecie) {
		return jpaRepositorio.findById(idEspecie).map(entityMapper::toDomino);
	}

	@Override
	public List<Especie> listarEspecies() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDomino).toList();
	}

	@Override
	public void eliminar(int idEspecie) {
		jpaRepositorio.deleteById(idEspecie);
	}
}
