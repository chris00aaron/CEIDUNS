package com.ceiduns.servicio;

import java.util.List;

import com.ceiduns.entidades.Matricula;

public interface MatriculaService extends CRUDService<Matricula, Long>{
	List<Matricula> listarPorAlumno(Long alumnoId);
	List<Matricula> listarPorCiclo(Long cicloId);
}
