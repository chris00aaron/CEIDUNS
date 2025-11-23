package com.ceiduns.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ceiduns.entidades.Nivel;
import com.ceiduns.repositorio.NivelRepository;

import java.util.List;
import java.util.Optional;

@Service
public class NivelServiceImpl implements NivelService {

    @Autowired
    private NivelRepository nivelRepo;

    @Override
    public Nivel registrar(Nivel nivel) {
        return nivelRepo.save(nivel);
    }

    @Override
    public List<Nivel> listarTodos() {
        return nivelRepo.findAll();
    }

    @Override
    public Optional<Nivel> obtenerPorId(Long id) {
        return nivelRepo.findById(id);
    }

    @Override
    public void eliminar(Long id) {
        nivelRepo.deleteById(id);
    }
}
