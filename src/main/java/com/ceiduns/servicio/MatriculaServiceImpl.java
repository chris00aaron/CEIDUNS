package com.ceiduns.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ceiduns.entidades.Matricula;
import com.ceiduns.repositorio.MatriculaRepository;

import java.util.List;
import java.util.Optional;

@Service
public class MatriculaServiceImpl implements MatriculaService {

    @Autowired
    private MatriculaRepository matriculaRepo;

    @Override
    public Matricula registrar(Matricula matricula) {
        return matriculaRepo.save(matricula);
    }

    @Override
    public List<Matricula> listarTodos() {
        return matriculaRepo.findAll();
    }

    @Override
    public Optional<Matricula> obtenerPorId(Long id) {
        return matriculaRepo.findById(id);
    }

    @Override
    public void eliminar(Long id) {
        matriculaRepo.deleteById(id);
    }
    
    @Override
    public List<Matricula> listarPorAlumno(Long alumnoId) {
        return matriculaRepo.findByAlumnoId(alumnoId);
    }
    
    @Override
    public List<Matricula> listarPorCiclo(Long cicloId) {
        return matriculaRepo.findByCicloId(cicloId);
    }
}

