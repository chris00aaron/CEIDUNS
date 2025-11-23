package com.ceiduns.controlador;

import com.ceiduns.entidades.Alumno;
import com.ceiduns.entidades.Nota;
import com.ceiduns.entidades.Matricula;
import com.ceiduns.servicio.AlumnoService;
import com.ceiduns.servicio.MatriculaService;
import com.ceiduns.servicio.NotaService;
import com.ceiduns.servicio.TipoNotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/notas")
public class NotaController {
    
    @Autowired
    private NotaService notaService;
    
    @Autowired
    private MatriculaService matriculaService;
    
    @Autowired
    private TipoNotaService tipoNotaService;
    
    @Autowired
    private AlumnoService alumnoService;

    @GetMapping
    public String listarNotas(Model modelo, Authentication auth) {
        // Si es ALUMNO, debe verificar su email primero
        if (auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/notas/verificar-identidad";
        }
        
        // ADMIN y PROFESOR ven todas las notas
        modelo.addAttribute("listaNotas", notaService.listarTodos());
        return "nota/notas";
    }

    @GetMapping("/verificar-identidad")
    public String mostrarVerificacionIdentidad(Authentication auth) {
        // Solo alumnos pueden acceder aquí
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/notas";
        }
        return "nota/verificarIdentidad";
    }

    @PostMapping("/verificar-identidad")
    public String procesarVerificacionIdentidad(@RequestParam("email") String email, 
                                              RedirectAttributes redirectAttributes,
                                              Authentication auth) {
        
        // Solo alumnos pueden usar esta funcionalidad
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/notas";
        }
        
        // Buscar alumno por email
        var alumnoOpt = alumnoService.obtenerPorEmail(email);
        
        if (alumnoOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Email no encontrado en el sistema");
            return "redirect:/notas/verificar-identidad";
        }
        
        // Guardar el ID del alumno en la sesión y redirigir a sus notas
        return "redirect:/notas/mis-notas/" + alumnoOpt.get().getId();
    }

    @GetMapping("/mis-notas/{alumnoId}")
    public String verMisNotas(@PathVariable Long alumnoId, 
                             Model modelo, 
                             Authentication auth) {
        
        // Solo alumnos pueden acceder a esta ruta
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/notas";
        }
        
        // Verificar que el alumno existe
        Alumno alumno = alumnoService.obtenerPorId(alumnoId)
                .orElseThrow(() -> new IllegalArgumentException("Alumno no encontrado"));
        
        // Obtener las matrículas del alumno
        List<Matricula> matriculasAlumno = matriculaService.listarPorAlumno(alumnoId);
        
        // Obtener las notas del alumno a través de sus matrículas
        List<Nota> notasAlumno = notaService.listarPorAlumno(alumnoId);
        
        // Agrupar notas por matrícula para facilitar el procesamiento en la vista
        Map<Long, List<Nota>> notasPorMatricula = notasAlumno.stream()
                .collect(Collectors.groupingBy(nota -> nota.getMatricula().getId()));
        
        // Calcular promedio general si hay notas
        double promedioGeneral = 0.0;
        if (!notasAlumno.isEmpty()) {
            promedioGeneral = notasAlumno.stream()
                    .mapToDouble(nota -> nota.getValor() * nota.getTipoNota().getPeso())
                    .sum();
        }
        
        // Calcular promedios por matrícula
        Map<Long, Double> promediosPorMatricula = matriculasAlumno.stream()
                .collect(Collectors.toMap(
                    Matricula::getId,
                    matricula -> {
                        List<Nota> notasMatricula = notasPorMatricula.get(matricula.getId());
                        if (notasMatricula == null || notasMatricula.isEmpty()) {
                            return 0.0;
                        }
                        return notasMatricula.stream()
                                .mapToDouble(nota -> nota.getValor() * nota.getTipoNota().getPeso())
                                .sum();
                    }
                ));
        
        modelo.addAttribute("listaNotas", notasAlumno);
        modelo.addAttribute("matriculas", matriculasAlumno);
        modelo.addAttribute("notasPorMatricula", notasPorMatricula);
        modelo.addAttribute("promediosPorMatricula", promediosPorMatricula);
        modelo.addAttribute("alumno", alumno);
        modelo.addAttribute("promedioGeneral", Math.round(promedioGeneral * 100.0) / 100.0);
        modelo.addAttribute("esAlumnoVerificado", true);
        
        return "nota/misNotas";
    }

    // Los siguientes métodos solo para ADMIN y PROFESOR
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model modelo, Authentication auth) {
        // Solo ADMIN y PROFESOR pueden crear notas
        if (auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/notas/verificar-identidad";
        }
        
        modelo.addAttribute("nota", new Nota());
        modelo.addAttribute("matriculas", matriculaService.listarTodos());
        modelo.addAttribute("tiposNota", tipoNotaService.listarTodos());
        return "nota/formNota";
    }

    @PostMapping("/guardar")
    public String guardarNota(@ModelAttribute Nota nota, Authentication auth) {
        // Solo ADMIN y PROFESOR pueden guardar notas
        if (auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/notas/verificar-identidad";
        }
        
        notaService.registrar(nota);
        return "redirect:/notas";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model modelo, Authentication auth) {
        // Solo ADMIN y PROFESOR pueden editar notas
        if (auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/notas/verificar-identidad";
        }
        
        Nota nota = notaService.obtenerPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("ID inválido"));
        modelo.addAttribute("nota", nota);
        modelo.addAttribute("matriculas", matriculaService.listarTodos());
        modelo.addAttribute("tiposNota", tipoNotaService.listarTodos());
        return "nota/formNota";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarNota(@PathVariable Long id, Authentication auth) {
        // Solo ADMIN y PROFESOR pueden eliminar notas
        if (auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/notas/verificar-identidad";
        }
        
        notaService.eliminar(id);
        return "redirect:/notas";
    }
}