package com.ceiduns.servicio;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ceiduns.entidades.TipoNota;
import com.ceiduns.repositorio.TipoNotaRepository;

@Service
public class TipoNotaServiceImpl implements TipoNotaService {

    @Autowired
    private TipoNotaRepository tipoNotaRepo;

    @Override
    public TipoNota registrar(TipoNota entidad) {
        return tipoNotaRepo.save(entidad);
    }

    @Override
    public List<TipoNota> listarTodos() {
        return tipoNotaRepo.findAll();
    }

    @Override
    public Optional<TipoNota> obtenerPorId(Long id) {
        return tipoNotaRepo.findById(id);
    }

    @Override
    public void eliminar(Long id) {
        tipoNotaRepo.deleteById(id);
    }
}
