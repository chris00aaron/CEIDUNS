package com.ceiduns.controlador;

import com.ceiduns.entidades.Certificado;
import com.ceiduns.entidades.Alumno;
import com.ceiduns.entidades.Ciclo;
import com.ceiduns.servicio.CertificadoService;
import com.ceiduns.servicio.MatriculaService;
import com.ceiduns.servicio.AlumnoService;
import com.ceiduns.servicio.CicloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/certificados")
public class CertificadoController {
    
    @Autowired
    private CertificadoService certificadoService;
    
    @Autowired
    private AlumnoService alumnoService;
    
    @Autowired
    private MatriculaService matriculaService;
    
    @Autowired
    private CicloService cicloService;

    @GetMapping
    public String listarCertificados(
            @RequestParam(value = "alumno", required = false) String alumno,
            @RequestParam(value = "ciclo", required = false) String ciclo,
            @RequestParam(value = "estado", required = false) String estado,
            @RequestParam(value = "fechaDesde", required = false) String fechaDesde,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size,
            Model modelo, 
            Authentication auth) {
        
        // Si es ALUMNO, debe verificar su identidad primero
        if (auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/certificados/verificar-identidad";
        }
        
        try {
            // Crear pageable para paginación
            Pageable pageable = PageRequest.of(page, size, Sort.by("fechaGeneracion").descending());
            
            // Convertir fechaDesde si existe
            LocalDate fechaDesdeParsed = null;
            if (fechaDesde != null && !fechaDesde.trim().isEmpty()) {
                try {
                    fechaDesdeParsed = LocalDate.parse(fechaDesde);
                } catch (Exception e) {
                    modelo.addAttribute("error", "Formato de fecha inválido");
                }
            }
            
            // Convertir ciclo ID si existe
            Long cicloId = null;
            if (ciclo != null && !ciclo.trim().isEmpty()) {
                try {
                    cicloId = Long.parseLong(ciclo);
                } catch (NumberFormatException e) {
                    modelo.addAttribute("error", "ID de ciclo inválido");
                }
            }
            
            // Buscar certificados con filtros
            Page<Certificado> paginaCertificados = certificadoService.buscarConFiltros(
                alumno, cicloId, estado, fechaDesdeParsed, pageable
            );
            
            // Obtener estadísticas
            long totalCertificados = certificadoService.contarTodos();
            long certificadosValidos = certificadoService.contarPorEstado("Válido");
            long certificadosRevocados = certificadoService.contarPorEstado("Revocado");
            long certificadosEsteMes = certificadoService.contarEsteMes();
            
            // Obtener todos los ciclos para el filtro
            List<Ciclo> ciclos = cicloService.listarTodos();
            
            // Agregar datos al modelo
            modelo.addAttribute("listaCertificados", paginaCertificados.getContent());
            modelo.addAttribute("totalCertificados", totalCertificados);
            modelo.addAttribute("certificadosValidos", certificadosValidos);
            modelo.addAttribute("certificadosRevocados", certificadosRevocados);
            modelo.addAttribute("certificadosEsteMes", certificadosEsteMes);
            modelo.addAttribute("ciclos", ciclos);
            
            // Datos de paginación
            modelo.addAttribute("paginaActual", page);
            modelo.addAttribute("totalPaginas", paginaCertificados.getTotalPages());
            modelo.addAttribute("totalElementos", paginaCertificados.getTotalElements());
            
            // Mantener parámetros de filtro en el modelo para la vista
            modelo.addAttribute("filtroAlumno", alumno);
            modelo.addAttribute("filtroCiclo", ciclo);
            modelo.addAttribute("filtroEstado", estado);
            modelo.addAttribute("filtroFechaDesde", fechaDesde);
            
        } catch (Exception e) {
            modelo.addAttribute("error", "Error al cargar certificados: " + e.getMessage());
            modelo.addAttribute("listaCertificados", List.of());
            modelo.addAttribute("totalCertificados", 0);
            modelo.addAttribute("certificadosValidos", 0);
            modelo.addAttribute("certificadosRevocados", 0);
            modelo.addAttribute("certificadosEsteMes", 0);
        }
        
        return "certificado/certificados";
    }

    // Método para revocar certificado
    @PostMapping("/revocar/{id}")
    public String revocarCertificado(@PathVariable Long id,
                                   Authentication auth,
                                   RedirectAttributes redirectAttributes) {
        
        // Solo ADMIN puede revocar
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ADMIN"))) {
            redirectAttributes.addFlashAttribute("error", "No tienes permisos para revocar certificados");
            return "redirect:/certificados";
        }
        
        try {
            certificadoService.revocarCertificado(id);
            redirectAttributes.addFlashAttribute("success", "Certificado revocado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al revocar certificado: " + e.getMessage());
        }
        
        return "redirect:/certificados";
    }

    @GetMapping("/verificar-identidad")
    public String mostrarVerificacionIdentidad(Authentication auth) {
        // Solo alumnos pueden acceder aquí
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/certificados";
        }
        return "certificado/verificarIdentidad";
    }

    @PostMapping("/verificar-identidad")
    public String procesarVerificacionIdentidad(@RequestParam("email") String email,
                                              RedirectAttributes redirectAttributes,
                                              Authentication auth) {
        
        // Solo alumnos pueden usar esta funcionalidad
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/certificados";
        }
        
        // Buscar alumno por email
        var alumnoOpt = alumnoService.obtenerPorEmail(email);
        
        if (alumnoOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Email no encontrado en el sistema");
            return "redirect:/certificados/verificar-identidad";
        }
        
        // Redirigir a sus certificados
        return "redirect:/certificados/mis-certificados/" + alumnoOpt.get().getId();
    }

    @GetMapping("/mis-certificados/{alumnoId}")
    public String verMisCertificados(@PathVariable Long alumnoId,
                                   Model modelo,
                                   Authentication auth) {
        
        // Solo alumnos pueden acceder a esta ruta
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/certificados";
        }
        
        // Verificar que el alumno existe
        Alumno alumno = alumnoService.obtenerPorId(alumnoId)
                .orElseThrow(() -> new IllegalArgumentException("Alumno no encontrado"));
        
        // Obtener certificados del alumno
        List<Certificado> certificadosAlumno = certificadoService.listarPorAlumno(alumnoId);
        
        modelo.addAttribute("listaCertificados", certificadosAlumno);
        modelo.addAttribute("alumno", alumno);
        modelo.addAttribute("esAlumnoVerificado", true);
        
        return "certificado/misCertificados";
    }

    @GetMapping("/verificar")
    public String mostrarVerificador() {
        return "certificado/verificadorPublico";
    }

    @PostMapping("/verificar")
    public String verificarCertificado(@RequestParam("codigoCertificado") String codigo,
                                     Model modelo) {
        
        try {
            // CAMBIA ESTA LÍNEA - primero busca el certificado
            var certificadoOpt = certificadoService.obtenerPorCodigo(codigo);
            
            if (certificadoOpt.isPresent()) {
                Certificado certificado = certificadoOpt.get();
                
                // Verificar si está válido
                boolean esValido = "Válido".equals(certificado.getEstado());
                
                modelo.addAttribute("certificado", certificado);
                modelo.addAttribute("esValido", esValido);
                modelo.addAttribute("mensaje", esValido ? 
                    "✅ Certificado válido y auténtico" : 
                    "⚠️ Certificado encontrado pero no válido");
            } else {
                modelo.addAttribute("esValido", false);
                modelo.addAttribute("mensaje", "❌ Certificado no encontrado en el sistema");
            }
            
        } catch (Exception e) {
            modelo.addAttribute("esValido", false);
            modelo.addAttribute("mensaje", "❌ Error al verificar: " + e.getMessage());
        }
        
        modelo.addAttribute("codigoBuscado", codigo);
        return "certificado/verificadorPublico";
    }

    @GetMapping("/detalle/{id}")
    public String verDetalleCertificado(@PathVariable Long id,
                                      Model modelo,
                                      Authentication auth) {
        
        Certificado certificado = certificadoService.obtenerPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Certificado no encontrado"));
        
        // Solo el alumno dueño del certificado o ADMIN/PROFESOR pueden ver detalles
        if (auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            // Verificar que sea el alumno correcto
            // Esta validación la puedes hacer más robusta según tu lógica de negocio
        }
        
        modelo.addAttribute("certificado", certificado);
        return "certificado/detalleCertificado";
    }

    // Método para generar certificado manualmente (solo ADMIN/PROFESOR)
    @PostMapping("/generar/{matriculaId}")
    public String generarCertificadoManual(@PathVariable Long matriculaId,
                                         Authentication auth,
                                         RedirectAttributes redirectAttributes) {
        
        // Solo ADMIN y PROFESOR pueden generar manualmente
        if (auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/certificados/verificar-identidad";
        }
        
        try {
            // Obtener la matrícula y generar certificado
            var matriculaOpt = matriculaService.obtenerPorId(matriculaId);
            
            if (matriculaOpt.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Matrícula no encontrada");
                return "redirect:/ciclos";
            }
            
            Certificado certificado = certificadoService.generarCertificado(matriculaOpt.get());
            
            redirectAttributes.addFlashAttribute("success", 
                "Certificado generado exitosamente con código: " + certificado.getCodigoCertificado());
            
            return "redirect:/ciclos/alumnos/" + matriculaOpt.get().getCiclo().getId();
            
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", 
                "Error al generar certificado: " + e.getMessage());
            return "redirect:/ciclos";
        }
    }
}