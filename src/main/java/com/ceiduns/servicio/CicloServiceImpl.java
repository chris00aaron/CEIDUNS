package com.ceiduns.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ceiduns.entidades.Ciclo;
import com.ceiduns.repositorio.CicloRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CicloServiceImpl implements CicloService {

    @Autowired
    private CicloRepository cicloRepo;

    @Override
    public Ciclo registrar(Ciclo ciclo) {
        return cicloRepo.save(ciclo);
    }

    @Override
    public List<Ciclo> listarTodos() {
        return cicloRepo.findAll();
    }

    @Override
    public Optional<Ciclo> obtenerPorId(Long id) {
        return cicloRepo.findById(id);
    }

    @Override
    public void eliminar(Long id) {
        cicloRepo.deleteById(id);
    }
    
    @Override
    public List<Ciclo> listarPorProfesor(Long profesorId) {
        return cicloRepo.findByProfesorId(profesorId);
    }
    
    @Override
    public Ciclo actualizar(Ciclo ciclo) {
        return cicloRepo.save(ciclo);
    }
}
