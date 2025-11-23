package com.ceiduns.servicio;

import com.ceiduns.entidades.*;
import com.ceiduns.repositorio.CertificadoRepository;
import com.ceiduns.dto.CertificadoDTO;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.criteria.Predicate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CertificadoService {
    
    @Autowired
    private CertificadoRepository certificadoRepository;
    
    @Autowired
    private FirmaDigitalService firmaDigitalService;
    
    @Autowired
    private NotaService notaService;
    
    @Autowired
    private TipoNotaService tipoNotaService;
    
    @Autowired
    private EmailService emailService;
    
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    @Transactional
    public Certificado generarCertificado(Matricula matricula) {
        // Verificar si ya existe un certificado para esta matrícula
        if (certificadoRepository.existsByMatriculaId(matricula.getId())) {
            throw new RuntimeException("Ya existe un certificado para esta matrícula");
        }
        
        // Obtener todas las notas de la matrícula
        List<Nota> notas = notaService.listarPorMatricula(matricula.getId());
        List<TipoNota> tiposNotaRequeridos = tipoNotaService.listarTodos();
        
        // Verificar que todas las notas requeridas estén completas
        if (!todasLasNotasCompletas(notas, tiposNotaRequeridos)) {
            throw new RuntimeException("No se pueden generar el certificado. Faltan notas por completar.");
        }
        
        // Calcular promedio final
        Double promedioFinal = calcularPromedioFinal(notas);
        
        // Verificar que el promedio sea aprobatorio (≥ 11.0)
        if (promedioFinal < 11.0) {
            throw new RuntimeException("No se puede generar el certificado. El promedio final debe ser mayor o igual a 11.0");
        }
        
        // Crear DTO con datos del certificado
        CertificadoDTO certificadoDTO = crearCertificadoDTO(matricula, notas, promedioFinal);
        
        try {
            // Convertir a JSON
            String datosCertificado = objectMapper.writeValueAsString(certificadoDTO);
            
            // Generar firma digital
            String firmaDigital = firmaDigitalService.generarFirmaDigital(datosCertificado);
            
            // Generar código único del certificado
            String codigoCertificado = firmaDigitalService.generarCodigoCertificado(
                matricula.getAlumno().getId(), 
                matricula.getCiclo().getId()
            );
            
            // Crear y guardar certificado
            Certificado certificado = new Certificado();
            certificado.setMatricula(matricula);
            certificado.setCodigoCertificado(codigoCertificado);
            certificado.setFirmaDigital(firmaDigital);
            certificado.setFechaGeneracion(LocalDateTime.now());
            certificado.setPromedioFinal(promedioFinal);
            certificado.setDatosCertificado(datosCertificado);
            certificado.setEstado("Válido");
            
            Certificado certificadoGuardado = certificadoRepository.save(certificado);
            
            // Enviar notificación por email al alumno
            emailService.enviarCertificadoGenerado(certificado);
            
            return certificadoGuardado;
            
        } catch (Exception e) {
            throw new RuntimeException("Error al generar el certificado: " + e.getMessage(), e);
        }
    }
    
    private boolean todasLasNotasCompletas(List<Nota> notas, List<TipoNota> tiposRequeridos) {
        // Verificar que exista al menos una nota para cada tipo requerido
        List<Long> tiposNotasPresentes = notas.stream()
            .map(nota -> nota.getTipoNota().getId())
            .distinct()
            .collect(Collectors.toList());
            
        List<Long> tiposRequeridos_ids = tiposRequeridos.stream()
            .map(TipoNota::getId)
            .collect(Collectors.toList());
            
        return tiposNotasPresentes.containsAll(tiposRequeridos_ids);
    }
    
    private Double calcularPromedioFinal(List<Nota> notas) {
        double sumatoriaPonderada = notas.stream()
            .mapToDouble(nota -> nota.getValor() * nota.getTipoNota().getPeso())
            .sum();
            
        double sumaPesos = notas.stream()
            .mapToDouble(nota -> nota.getTipoNota().getPeso())
            .sum();
            
        return sumaPesos > 0 ? sumatoriaPonderada / sumaPesos : 0.0;
    }
    
    private CertificadoDTO crearCertificadoDTO(Matricula matricula, List<Nota> notas, Double promedio) {
        CertificadoDTO dto = new CertificadoDTO();
        
        // Datos del alumno
        dto.setAlumnoId(matricula.getAlumno().getId());
        dto.setNombreCompleto(matricula.getAlumno().getNombres() + " " + matricula.getAlumno().getApellidos());
        dto.setEmail(matricula.getAlumno().getEmail());
        
        // Datos del ciclo
        dto.setCicloId(matricula.getCiclo().getId());
        dto.setNombreCiclo("Ciclo " + matricula.getCiclo().getNumero());
        dto.setIdioma(matricula.getCiclo().getIdioma().getNombre());
        dto.setNivel(matricula.getCiclo().getNivel().getNombre());
        dto.setModalidad(matricula.getCiclo().getModalidad().getNombre());
        
        dto.setPromedioFinal(Math.round(promedio * 100.0) / 100.0);
        dto.setFechaCompletacion(LocalDateTime.now());
        
        // Convertir notas
        List<CertificadoDTO.NotaCertificadoDTO> notasDTO = notas.stream()
            .map(nota -> new CertificadoDTO.NotaCertificadoDTO(
                nota.getTipoNota().getNombre(),
                nota.getValor(),
                nota.getTipoNota().getPeso()
            ))
            .collect(Collectors.toList());
        dto.setNotas(notasDTO);
        
        return dto;
    }
    
    public boolean verificarCertificado(String codigoCertificado) {
        Optional<Certificado> certificado = certificadoRepository.findByCodigoCertificado(codigoCertificado);
        if (certificado.isEmpty()) {
            return false;
        }
        
        return firmaDigitalService.verificarFirmaDigital(
            certificado.get().getDatosCertificado(),
            certificado.get().getFirmaDigital()
        );
    }
    
    public List<Certificado> listarPorAlumno(Long alumnoId) {
        return certificadoRepository.findByMatricula_AlumnoId(alumnoId);
    }
    
    public Optional<Certificado> obtenerPorId(Long id) {
        return certificadoRepository.findById(id);
    }
    
    public Optional<Certificado> obtenerPorMatricula(Long matriculaId) {
        return certificadoRepository.findByMatriculaId(matriculaId);
    }
    
    public Optional<Certificado> obtenerPorCodigo(String codigo) {
        return certificadoRepository.findByCodigoCertificado(codigo);
    }
    
    public Page<Certificado> buscarConFiltros(String alumno, Long cicloId, String estado, 
            LocalDate fechaDesde, Pageable pageable) {

Specification<Certificado> spec = (root, query, criteriaBuilder) -> {
List<Predicate> predicates = new ArrayList<>();

// Filtro por alumno (nombre o email)
if (alumno != null && !alumno.trim().isEmpty()) {
String alumnoLike = "%" + alumno.toLowerCase() + "%";
Predicate nombrePredicate = criteriaBuilder.like(
criteriaBuilder.lower(
criteriaBuilder.concat(
criteriaBuilder.concat(root.get("matricula").get("alumno").get("nombres"), " "),
root.get("matricula").get("alumno").get("apellidos")
)
), alumnoLike
);
Predicate emailPredicate = criteriaBuilder.like(
criteriaBuilder.lower(root.get("matricula").get("alumno").get("email")), 
alumnoLike
);
predicates.add(criteriaBuilder.or(nombrePredicate, emailPredicate));
}

// Filtro por ciclo
if (cicloId != null) {
predicates.add(criteriaBuilder.equal(
root.get("matricula").get("ciclo").get("id"), cicloId
));
}

// Filtro por estado
if (estado != null && !estado.trim().isEmpty()) {
predicates.add(criteriaBuilder.equal(root.get("estado"), estado));
}

// Filtro por fecha desde
if (fechaDesde != null) {
LocalDateTime fechaDesdeDateTime = fechaDesde.atStartOfDay();
predicates.add(criteriaBuilder.greaterThanOrEqualTo(
root.get("fechaGeneracion"), fechaDesdeDateTime
));
}

return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
};

return certificadoRepository.findAll(spec, pageable);
}

public long contarTodos() {
return certificadoRepository.count();
}

public long contarPorEstado(String estado) {
return certificadoRepository.countByEstado(estado);
}

public long contarEsteMes() {
YearMonth mesActual = YearMonth.now();
LocalDateTime inicioMes = mesActual.atDay(1).atStartOfDay();
LocalDateTime finMes = mesActual.atEndOfMonth().atTime(23, 59, 59);

return certificadoRepository.countByFechaGeneracionBetween(inicioMes, finMes);
}

public void revocarCertificado(Long certificadoId) {
Certificado certificado = certificadoRepository.findById(certificadoId)
.orElseThrow(() -> new IllegalArgumentException("Certificado no encontrado"));

if (!"Válido".equals(certificado.getEstado())) {
throw new IllegalStateException("Solo se pueden revocar certificados válidos");
}

certificado.setEstado("Revocado");
certificadoRepository.save(certificado);
}
}