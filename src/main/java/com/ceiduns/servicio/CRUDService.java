package com.ceiduns.servicio;

import java.util.List;
import java.util.Optional;

public interface CRUDService<T, ID> {
	T registrar(T entidad);
	List<T> listarTodos();
	Optional<T> obtenerPorId(ID id);
	void eliminar(ID id);
}
