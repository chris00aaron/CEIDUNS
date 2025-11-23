package com.ceiduns.servicio;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ceiduns.entidades.Alumno;
import com.ceiduns.repositorio.AlumnoRepository;

@Service
public class AlumnoServiceImpl implements AlumnoService{

	@Autowired
    private AlumnoRepository alumnoRepo;
	
	@Override
	public Alumno registrar(Alumno entidad) {
		return alumnoRepo.save(entidad);
	}

	@Override
	public List<Alumno> listarTodos() {
		return alumnoRepo.findAll();
	}

	@Override
	public Optional<Alumno> obtenerPorId(Long id) {
		return alumnoRepo.findById(id);
	}

	@Override
	public void eliminar(Long id) {
		alumnoRepo.deleteById(id);;
	}
	
	public Optional<Alumno> obtenerPorEmail(String email) {
		return alumnoRepo.findByEmail(email);
	}

}
