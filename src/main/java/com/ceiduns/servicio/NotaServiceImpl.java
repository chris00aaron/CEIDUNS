package com.ceiduns.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ceiduns.entidades.Nota;
import com.ceiduns.repositorio.NotaRepository;

import java.util.List;
import java.util.Optional;

@Service
public class NotaServiceImpl implements NotaService {

    @Autowired
    private NotaRepository notaRepo;

    @Override
    public Nota registrar(Nota nota) {
        return notaRepo.save(nota);
    }

    @Override
    public List<Nota> listarTodos() {
        return notaRepo.findAll();
    }

    @Override
    public Optional<Nota> obtenerPorId(Long id) {
        return notaRepo.findById(id);
    }

    @Override
    public void eliminar(Long id) {
        notaRepo.deleteById(id);
    }
    
    @Override
    public List<Nota> listarPorAlumno(Long alumnoId) {
        return notaRepo.findByMatriculaAlumnoId(alumnoId);
    }
    
    @Override
    public List<Nota> listarPorCiclo(Long cicloId) {
        return notaRepo.findByMatriculaCicloId(cicloId);
    }
    
    @Override
    public boolean existeNotaPorMatriculaYTipo(Long matriculaId, Long tipoNotaId) {
        return notaRepo.existsByMatriculaIdAndTipoNotaId(matriculaId, tipoNotaId);
    }
    
    @Override
    public List<Nota> listarPorMatricula(Long matriculaId) {
        return notaRepo.findByMatriculaId(matriculaId);
    }
}

