package com.ceiduns.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ceiduns.entidades.Nota;

public interface NotaRepository extends JpaRepository<Nota, Long>{
	List<Nota> findByMatriculaAlumnoId(Long alumnoId);
	@Query("SELECT n FROM Nota n WHERE n.matricula.ciclo.id = :cicloId ORDER BY n.matricula.alumno.apellidos, n.tipoNota.nombre")
	List<Nota> findByMatriculaCicloId(@Param("cicloId") Long cicloId);
	List<Nota> findByMatriculaId(Long matriculaId);
	boolean existsByMatriculaIdAndTipoNotaId(Long matriculaId, Long tipoNotaId);
}
