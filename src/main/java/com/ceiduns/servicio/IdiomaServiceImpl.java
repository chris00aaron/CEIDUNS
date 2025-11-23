package com.ceiduns.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ceiduns.entidades.Idioma;
import com.ceiduns.repositorio.IdiomaRepository;

import java.util.List;
import java.util.Optional;

@Service
public class IdiomaServiceImpl implements IdiomaService {

    @Autowired
    private IdiomaRepository idiomaRepo;

    @Override
    public Idioma registrar(Idioma idioma) {
        return idiomaRepo.save(idioma);
    }

    @Override
    public List<Idioma> listarTodos() {
        return idiomaRepo.findAll();
    }

    @Override
    public Optional<Idioma> obtenerPorId(Long id) {
        return idiomaRepo.findById(id);
    }

    @Override
    public void eliminar(Long id) {
        idiomaRepo.deleteById(id);
    }
}
