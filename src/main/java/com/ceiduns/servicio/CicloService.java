package com.ceiduns.servicio;

import java.util.List;

import com.ceiduns.entidades.Ciclo;

public interface CicloService extends CRUDService<Ciclo, Long>{
	List<Ciclo> listarPorProfesor(Long profesorId);
	Ciclo actualizar(Ciclo ciclo);
}
