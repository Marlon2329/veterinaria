package com.uisrael.veterinaria.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.veterinaria.dominio.entidades.Cita;
import com.uisrael.veterinaria.dominio.repositorio.ICitaRepositorio;
import com.uisrael.veterinaria.infraestructura.mapeadores.ICitaEntityPojoMapper;
import com.uisrael.veterinaria.infraestructura.persistencia.jpa.CitaEntity;
import com.uisrael.veterinaria.infraestructura.repositorios.ICitaJpaRepositorio;

public class CitaRepositorioImpl implements ICitaRepositorio {
	private final ICitaJpaRepositorio jpaRepositorio;
	private final ICitaEntityPojoMapper entityMapper;

	public CitaRepositorioImpl(ICitaJpaRepositorio jpaRepositorio, ICitaEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Cita guardar(Cita cita) {
		CitaEntity guardado = jpaRepositorio.save(entityMapper.toEntity(cita));
		return entityMapper.toDomino(guardado);
	}

	@Override
	public Optional<Cita> buscarPorId(int idCita) {
		return jpaRepositorio.findById(idCita).map(entityMapper::toDomino);
	}

	@Override
	public List<Cita> listarCitas() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDomino).toList();
	}

	@Override
	public void eliminar(int idCita) {
		jpaRepositorio.deleteById(idCita);
	}
}
