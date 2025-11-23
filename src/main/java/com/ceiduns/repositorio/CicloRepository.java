package com.ceiduns.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ceiduns.entidades.Ciclo;

public interface CicloRepository extends JpaRepository<Ciclo, Long>{
	List<Ciclo> findByProfesorId(Long profesorId);
}
