package com.ceiduns.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ceiduns.entidades.Matricula;

public interface MatriculaRepository extends JpaRepository<Matricula, Long>{
	List<Matricula> findByAlumnoId(Long alumnoId);
	List<Matricula> findByCicloId(Long cicloId);
}
