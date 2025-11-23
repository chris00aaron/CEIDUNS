package com.ceiduns.servicio;

import java.util.Optional;

import com.ceiduns.entidades.Alumno;

public interface AlumnoService extends CRUDService<Alumno, Long>{
	Optional<Alumno> obtenerPorEmail(String email);
}
