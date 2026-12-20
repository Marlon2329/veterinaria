package com.uisrael.veterinaria.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.veterinaria.dominio.entidades.Consulta;
import com.uisrael.veterinaria.dominio.repositorio.IConsultaRepositorio;
import com.uisrael.veterinaria.infraestructura.mapeadores.IConsultaEntityPojoMapper;
import com.uisrael.veterinaria.infraestructura.persistencia.jpa.ConsultaEntity;
import com.uisrael.veterinaria.infraestructura.repositorios.IConsultaJpaRepositorio;

public class ConsultaRepositorioImpl implements IConsultaRepositorio {
	private final IConsultaJpaRepositorio jpaRepositorio;
	private final IConsultaEntityPojoMapper entityMapper;

	public ConsultaRepositorioImpl(IConsultaJpaRepositorio jpaRepositorio, IConsultaEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Consulta guardar(Consulta consulta) {
		ConsultaEntity guardado = jpaRepositorio.save(entityMapper.toEntity(consulta));
		return entityMapper.toDomino(guardado);
	}

	@Override
	public Optional<Consulta> buscarPorId(int idConsulta) {
		return jpaRepositorio.findById(idConsulta).map(entityMapper::toDomino);
	}

	@Override
	public List<Consulta> listarConsultas() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDomino).toList();
	}

	@Override
	public void eliminar(int idConsulta) {
		jpaRepositorio.deleteById(idConsulta);
	}
}
