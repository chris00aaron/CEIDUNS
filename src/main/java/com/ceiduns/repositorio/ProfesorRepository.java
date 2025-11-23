package com.ceiduns.repositorio;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ceiduns.entidades.Profesor;

public interface ProfesorRepository extends JpaRepository<Profesor, Long>{
	Optional<Profesor> findByCorreo(String correo);
}
