package com.ceiduns.servicio;

import java.util.Optional;

import com.ceiduns.entidades.Profesor;

public interface ProfesorService extends CRUDService<Profesor, Long>{
	Optional<Profesor> obtenerPorCorreo(String correo);
}
