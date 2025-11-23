package com.ceiduns.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ceiduns.entidades.Modalidad;
import com.ceiduns.repositorio.ModalidadRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ModalidadServiceImpl implements ModalidadService {

    @Autowired
    private ModalidadRepository modalidadRepo;

    @Override
    public Modalidad registrar(Modalidad modalidad) {
        return modalidadRepo.save(modalidad);
    }

    @Override
    public List<Modalidad> listarTodos() {
        return modalidadRepo.findAll();
    }

    @Override
    public Optional<Modalidad> obtenerPorId(Long id) {
        return modalidadRepo.findById(id);
    }

    @Override
    public void eliminar(Long id) {
        modalidadRepo.deleteById(id);
    }
}
