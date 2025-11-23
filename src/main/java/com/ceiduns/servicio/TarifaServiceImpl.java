package com.ceiduns.servicio;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ceiduns.entidades.Tarifa;
import com.ceiduns.repositorio.TarifaRepository;

@Service
public class TarifaServiceImpl implements TarifaService {

    @Autowired
    private TarifaRepository tarifaRepo;

    @Override
    public Tarifa registrar(Tarifa entidad) {
        return tarifaRepo.save(entidad);
    }

    @Override
    public List<Tarifa> listarTodos() {
        return tarifaRepo.findAll();
    }

    @Override
    public Optional<Tarifa> obtenerPorId(Long id) {
        return tarifaRepo.findById(id);
    }

    @Override
    public void eliminar(Long id) {
        tarifaRepo.deleteById(id);
    }
}
