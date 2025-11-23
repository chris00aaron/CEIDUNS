package com.ceiduns.servicio;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ceiduns.entidades.Pago;
import com.ceiduns.repositorio.PagoRepository;

@Service
public class PagoServiceImpl implements PagoService {
    
    @Autowired
    private PagoRepository pagoRepo;
    
    @Override
    public Pago registrar(Pago entidad) {
        return pagoRepo.save(entidad);
    }
    
    @Override
    public List<Pago> listarTodos() {
        return pagoRepo.findAll();
    }
    
    @Override
    public Optional<Pago> obtenerPorId(Long id) {
        return pagoRepo.findById(id);
    }
    
    @Override
    public void eliminar(Long id) {
        pagoRepo.deleteById(id);
    }
    
    @Override
    public List<Pago> listarPorAlumno(Long alumnoId) {
        return pagoRepo.findByAlumnoId(alumnoId);
    }
}