package com.ceiduns.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ceiduns.entidades.Pago;

public interface PagoRepository extends JpaRepository<Pago, Long>{
	List<Pago> findByAlumnoId(Long alumnoId);
}
