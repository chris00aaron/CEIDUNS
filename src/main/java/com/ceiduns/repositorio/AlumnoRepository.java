package com.ceiduns.repositorio;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.ceiduns.entidades.Alumno;

public interface AlumnoRepository extends JpaRepository<Alumno, Long>{
	Optional<Alumno> findByEmail(String email);
}
