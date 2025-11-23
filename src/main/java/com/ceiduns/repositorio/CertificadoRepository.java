package com.ceiduns.repositorio;

import com.ceiduns.entidades.Certificado;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CertificadoRepository extends JpaRepository<Certificado, Long> {
    
    Optional<Certificado> findByMatriculaId(Long matriculaId);
    
    Optional<Certificado> findByCodigoCertificado(String codigoCertificado);
    
    List<Certificado> findByMatricula_AlumnoId(Long alumnoId);
    
    boolean existsByMatriculaId(Long matriculaId);
    
    long countByEstado(String estado);
    
    long countByFechaGeneracionBetween(LocalDateTime inicio, LocalDateTime fin);
    
    // Método para buscar por alumno
    @Query("SELECT c FROM Certificado c WHERE c.matricula.alumno.id = :alumnoId ORDER BY c.fechaGeneracion DESC")
    List<Certificado> findByAlumnoId(@Param("alumnoId") Long alumnoId);

	Page<Certificado> findAll(Specification<Certificado> spec, Pageable pageable);
}