package com.ceiduns.servicio;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ceiduns.entidades.TipoEstudiante;
import com.ceiduns.repositorio.TipoEstudianteRepository;

@Service
public class TipoEstudianteServiceImpl implements TipoEstudianteService{
	
	@Autowired
    private TipoEstudianteRepository tipoEstudianteRepo;

	@Override
	public TipoEstudiante registrar(TipoEstudiante entidad) {
		return tipoEstudianteRepo.save(entidad);
	}

	@Override
	public List<TipoEstudiante> listarTodos() {
		return tipoEstudianteRepo.findAll();
	}

	@Override
	public Optional<TipoEstudiante> obtenerPorId(Long id) {
		return tipoEstudianteRepo.findById(id);
	}

	@Override
	public void eliminar(Long id) {
		tipoEstudianteRepo.deleteById(id);
	}

}
