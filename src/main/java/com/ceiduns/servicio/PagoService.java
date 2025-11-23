package com.ceiduns.servicio;

import java.util.List;

import com.ceiduns.entidades.Pago;

public interface PagoService extends CRUDService<Pago, Long>{
	List<Pago> listarPorAlumno(Long alumnoId);
}
