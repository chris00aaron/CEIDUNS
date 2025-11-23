package com.ceiduns.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ceiduns.entidades.Aula;
import com.ceiduns.repositorio.AulaRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AulaServiceImpl implements AulaService {

    @Autowired
    private AulaRepository aulaRepo;

    @Override
    public Aula registrar(Aula aula) {
        return aulaRepo.save(aula);
    }

    @Override
    public List<Aula> listarTodos() {
        return aulaRepo.findAll();
    }

    @Override
    public Optional<Aula> obtenerPorId(Long id) {
        return aulaRepo.findById(id);
    }

    @Override
    public void eliminar(Long id) {
        aulaRepo.deleteById(id);
    }
}
