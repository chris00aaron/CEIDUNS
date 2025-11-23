package com.ceiduns.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ceiduns.entidades.Horario;
import com.ceiduns.repositorio.HorarioRepository;

import java.util.List;
import java.util.Optional;

@Service
public class HorarioServiceImpl implements HorarioService {

    @Autowired
    private HorarioRepository horarioRepo;

    @Override
    public Horario registrar(Horario horario) {
        return horarioRepo.save(horario);
    }

    @Override
    public List<Horario> listarTodos() {
        return horarioRepo.findAll();
    }

    @Override
    public Optional<Horario> obtenerPorId(Long id) {
        return horarioRepo.findById(id);
    }

    @Override
    public void eliminar(Long id) {
        horarioRepo.deleteById(id);
    }
}
