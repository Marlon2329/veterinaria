package com.uisrael.veterinaria.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.veterinaria.dominio.entidades.Veterinario;
import com.uisrael.veterinaria.dominio.repositorio.IVeterinarioRepositorio;
import com.uisrael.veterinaria.infraestructura.mapeadores.IVeterinarioEntityPojoMapper;
import com.uisrael.veterinaria.infraestructura.persistencia.jpa.VeterinarioEntity;
import com.uisrael.veterinaria.infraestructura.repositorios.IVeterinarioJpaRepositorio;

public class VeterinarioRepositorioImpl implements IVeterinarioRepositorio {
	private final IVeterinarioJpaRepositorio jpaRepositorio;
	private final IVeterinarioEntityPojoMapper entityMapper;

	public VeterinarioRepositorioImpl(IVeterinarioJpaRepositorio jpaRepositorio, IVeterinarioEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Veterinario guardar(Veterinario veterinario) {
		VeterinarioEntity guardado = jpaRepositorio.save(entityMapper.toEntity(veterinario));
		return entityMapper.toDomino(guardado);
	}

	@Override
	public Optional<Veterinario> buscarPorId(int idVeterinario) {
		return jpaRepositorio.findById(idVeterinario).map(entityMapper::toDomino);
	}

	@Override
	public List<Veterinario> listarVeterinarios() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDomino).toList();
	}

	@Override
	public void eliminar(int idVeterinario) {
		jpaRepositorio.deleteById(idVeterinario);
	}
}
