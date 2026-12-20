package com.uisrael.veterinaria.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.veterinaria.dominio.entidades.Mascota;
import com.uisrael.veterinaria.dominio.repositorio.IMascotaRepositorio;
import com.uisrael.veterinaria.infraestructura.mapeadores.IMascotaEntityPojoMapper;
import com.uisrael.veterinaria.infraestructura.persistencia.jpa.MascotaEntity;
import com.uisrael.veterinaria.infraestructura.repositorios.IMascotaJpaRepositorio;

public class MascotaRepositorioImpl implements IMascotaRepositorio {
	private final IMascotaJpaRepositorio jpaRepositorio;
	private final IMascotaEntityPojoMapper entityMapper;

	public MascotaRepositorioImpl(IMascotaJpaRepositorio jpaRepositorio, IMascotaEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Mascota guardar(Mascota mascota) {
		MascotaEntity guardado = jpaRepositorio.save(entityMapper.toEntity(mascota));
		return entityMapper.toDomino(guardado);
	}

	@Override
	public Optional<Mascota> buscarPorId(int idMascota) {
		return jpaRepositorio.findById(idMascota).map(entityMapper::toDomino);
	}

	@Override
	public List<Mascota> listarMascotas() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDomino).toList();
	}

	@Override
	public void eliminar(int idMascota) {
		jpaRepositorio.deleteById(idMascota);
	}
}
