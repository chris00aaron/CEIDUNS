package com.ceiduns.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ceiduns.entidades.Profesor;
import com.ceiduns.repositorio.ProfesorRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ProfesorServiceImpl implements ProfesorService {

    @Autowired
    private ProfesorRepository profesorRepo;

    @Override
    public Profesor registrar(Profesor profesor) {
        return profesorRepo.save(profesor);
    }

    @Override
    public List<Profesor> listarTodos() {
        return profesorRepo.findAll();
    }

    @Override
    public Optional<Profesor> obtenerPorId(Long id) {
        return profesorRepo.findById(id);
    }

    @Override
    public void eliminar(Long id) {
        profesorRepo.deleteById(id);
    }
    
    @Override
    public Optional<Profesor> obtenerPorCorreo(String correo) {
        return profesorRepo.findByCorreo(correo);
    }
}
