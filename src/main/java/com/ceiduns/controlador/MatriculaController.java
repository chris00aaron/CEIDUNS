package com.ceiduns.controlador;

import com.ceiduns.entidades.Alumno;
import com.ceiduns.entidades.Ciclo;
import com.ceiduns.entidades.Matricula;
import com.ceiduns.entidades.Pago;
import com.ceiduns.servicio.AlumnoService;
import com.ceiduns.servicio.CicloService;
import com.ceiduns.servicio.MatriculaService;
import com.ceiduns.servicio.PagoService;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/matriculas")
public class MatriculaController {

    @Autowired
    private MatriculaService matriculaService;

    @Autowired
    private AlumnoService alumnoService;

    @Autowired
    private CicloService cicloService;

    @Autowired
    private PagoService pagoService;

    @GetMapping
    public String listarMatriculas(Model modelo, Authentication auth) {
        // Si es ALUMNO, debe verificar su email primero
        if (auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/matriculas/verificar-identidad";
        }
        
        // ADMIN y SECRETARIA ven todas las matriculas
        modelo.addAttribute("listaMatriculas", matriculaService.listarTodos());
        return "matricula/matriculas";
    }
    
    @GetMapping("/verificar-identidad")
    public String mostrarVerificacionIdentidad(Authentication auth) {
        // Solo alumnos pueden acceder aquí
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/matriculas";
        }
        return "matricula/verificarIdentidad";
    }

    @PostMapping("/verificar-identidad")
    public String procesarVerificacionIdentidad(@RequestParam("email") String email, 
                                              RedirectAttributes redirectAttributes,
                                              Authentication auth) {
        
        // Solo alumnos pueden usar esta funcionalidad
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/matriculas";
        }
        
        // Buscar alumno por email
        var alumnoOpt = alumnoService.obtenerPorEmail(email);
        
        if (alumnoOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Email no encontrado en el sistema");
            return "redirect:/matriculas/verificar-identidad";
        }
        
        // Guardar el ID del alumno en la sesión y redirigir a sus matriculas
        return "redirect:/matriculas/mis-matriculas/" + alumnoOpt.get().getId();
    }

    @GetMapping("/mis-matriculas/{alumnoId}")
    public String verMisMatriculas(@PathVariable Long alumnoId, 
                                 Model modelo, 
                                 Authentication auth) {
        
        // Solo alumnos pueden acceder a esta ruta
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/matriculas";
        }
        
        // Verificar que el alumno existe
        Alumno alumno = alumnoService.obtenerPorId(alumnoId)
                .orElseThrow(() -> new IllegalArgumentException("Alumno no encontrado"));
        
        // Obtener las matriculas del alumno
        List<Matricula> listaMatriculas = matriculaService.listarPorAlumno(alumnoId);
        
        // Calcular estadísticas
        long matriculasActivas = listaMatriculas.stream()
                .filter(matricula -> "Activo".equals(matricula.getEstado()))
                .count();
        
        long matriculasCompletadas = listaMatriculas.stream()
                .filter(matricula -> "Completado".equals(matricula.getEstado()))
                .count();
        
        modelo.addAttribute("listaMatriculas", listaMatriculas);
        modelo.addAttribute("alumno", alumno);
        modelo.addAttribute("esAlumnoVerificado", true);
        modelo.addAttribute("matriculasActivas", matriculasActivas);
        modelo.addAttribute("matriculasCompletadas", matriculasCompletadas);
        
        return "matricula/misMatriculas";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioMatricula(@RequestParam(value = "alumnoId", required = false) Long alumnoId,
                                           Model modelo, 
                                           Authentication auth) {
        
        if (auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            // Los alumnos necesitan tener un alumnoId verificado
            if (alumnoId == null) {
                return "redirect:/matriculas/verificar-identidad";
            }
            
            // Verificar que el alumno existe
            Alumno alumno = alumnoService.obtenerPorId(alumnoId)
                    .orElseThrow(() -> new IllegalArgumentException("Alumno no encontrado"));
            
            return mostrarFormularioCompleto(modelo, alumno);
        }
        
        // Para ADMIN y SECRETARIA, mostrar el formulario directo
        return mostrarFormularioCompleto(modelo, null);
    }
    
    @GetMapping("/nuevo-con-alumno/{alumnoId}")
    public String mostrarFormularioConAlumno(@PathVariable Long alumnoId, 
                                           Model modelo, 
                                           Authentication auth) {
        
        // Solo alumnos pueden acceder a esta ruta
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/matriculas/nuevo";
        }
        
        // Verificar que el alumno existe
        Alumno alumno = alumnoService.obtenerPorId(alumnoId)
                .orElseThrow(() -> new IllegalArgumentException("Alumno no encontrado"));
        
        return mostrarFormularioCompleto(modelo, alumno);
    }

    private String mostrarFormularioCompleto(Model modelo, Alumno alumnoSeleccionado) {
        Matricula matricula = new Matricula();
        
        if (alumnoSeleccionado != null) {
            // Alumno específico (viene de verificación)
            matricula.setAlumno(alumnoSeleccionado);
            modelo.addAttribute("alumnos", Collections.singletonList(alumnoSeleccionado));
            modelo.addAttribute("alumnoFijo", true);
            
            // Solo mostrar pagos del alumno específico
            modelo.addAttribute("pagos", pagoService.listarPorAlumno(alumnoSeleccionado.getId()));
        } else {
            // Todos los alumnos (ADMIN/SECRETARIA)
            modelo.addAttribute("alumnos", alumnoService.listarTodos());
            modelo.addAttribute("alumnoFijo", false);
            modelo.addAttribute("pagos", pagoService.listarTodos());
        }
        
        modelo.addAttribute("matricula", matricula);
        modelo.addAttribute("ciclos", cicloService.listarTodos());
        return "matricula/formMatricula";
    }

    @PostMapping("/guardar")
    public String guardarMatricula(@ModelAttribute Matricula matricula, Authentication auth) {
        
        // Buscar y validar Alumno
        Alumno alumno = alumnoService.obtenerPorId(matricula.getAlumno().getId())
                .orElseThrow(() -> new IllegalArgumentException("Alumno no encontrado"));
        matricula.setAlumno(alumno);
        
        // Buscar y validar Ciclo
        Ciclo ciclo = cicloService.obtenerPorId(matricula.getCiclo().getId())
                .orElseThrow(() -> new IllegalArgumentException("Ciclo no encontrado"));
        matricula.setCiclo(ciclo);
        
        // Buscar y validar Pago
        Pago pago = pagoService.obtenerPorId(matricula.getPago().getId())
                .orElseThrow(() -> new IllegalArgumentException("Pago no encontrado"));
        matricula.setPago(pago);
        
        matriculaService.registrar(matricula);
        
        // Redirigir según el rol
        if (auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/matriculas/mis-matriculas/" + alumno.getId();
        } else {
            return "redirect:/matriculas";
        }
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model modelo, Authentication auth) {
        Matricula matricula = matriculaService.obtenerPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("ID inválido"));
        
        modelo.addAttribute("matricula", matricula);
        modelo.addAttribute("ciclos", cicloService.listarTodos());
        
        // Verificar si es un alumno
        if (auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            // Para alumnos: solo pueden editar sus propias matrículas
            modelo.addAttribute("alumnos", Collections.singletonList(matricula.getAlumno()));
            modelo.addAttribute("alumnoFijo", true);
            modelo.addAttribute("pagos", pagoService.listarPorAlumno(matricula.getAlumno().getId()));
        } else {
            // Para ADMIN/SECRETARIA: pueden editar cualquier matrícula
            modelo.addAttribute("alumnos", alumnoService.listarTodos());
            modelo.addAttribute("alumnoFijo", false);
            modelo.addAttribute("pagos", pagoService.listarTodos());
        }
        
        return "matricula/formMatricula";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarMatricula(@PathVariable Long id) {
        matriculaService.eliminar(id);
        return "redirect:/matriculas";
    }
}
