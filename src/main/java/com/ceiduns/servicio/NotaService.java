package com.ceiduns.servicio;

import java.util.List;

import com.ceiduns.entidades.Nota;

public interface NotaService extends CRUDService<Nota, Long>{
	List<Nota> listarPorAlumno(Long alumnoId);
	List<Nota> listarPorCiclo(Long cicloId);
	List<Nota> listarPorMatricula(Long matriculaId);
	boolean existeNotaPorMatriculaYTipo(Long matriculaId, Long tipoNotaId);
}
