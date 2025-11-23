package com.ceiduns.controlador;

import com.ceiduns.entidades.*;
import com.ceiduns.servicio.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/ciclos")
public class CicloController {

    @Autowired
    private CicloService cicloService;
    
    @Autowired
    private ProfesorService profesorService;
    
    @Autowired
    private MatriculaService matriculaService;
    
    @Autowired
    private NotaService notaService;
    
    @Autowired
    private TipoNotaService tipoNotaService;
    
    @Autowired
    private CertificadoService certificadoService;    
    
    // Otros servicios para ADMIN/SECRETARIA
    @Autowired
    private HorarioService horarioService;
    
    @Autowired
    private NivelService nivelService;
    
    @Autowired
    private ModalidadService modalidadService;
    
    @Autowired
    private IdiomaService idiomaService;

    @GetMapping
    public String listarCiclos(Model modelo, Authentication auth) {
        // Si es PROFESOR, debe verificar su correo primero
        if (auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_PROFESOR"))) {
            return "redirect:/ciclos/verificar-identidad";
        }
        
        // ADMIN y SECRETARIA ven todos los ciclos
        modelo.addAttribute("listaCiclos", cicloService.listarTodos());
        return "ciclo/ciclos";
    }

    @GetMapping("/verificar-identidad")
    public String mostrarVerificacionIdentidad(Authentication auth) {
        // Solo profesores pueden acceder aquí
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_PROFESOR"))) {
            return "redirect:/ciclos";
        }
        return "ciclo/verificarIdentidadProfesor";
    }

    @PostMapping("/verificar-identidad")
    public String procesarVerificacionIdentidad(@RequestParam("correo") String correo,
                                              RedirectAttributes redirectAttributes,
                                              Authentication auth) {
        
        // Solo profesores pueden usar esta funcionalidad
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_PROFESOR"))) {
            return "redirect:/ciclos";
        }
        
        // Buscar profesor por correo
        var profesorOpt = profesorService.obtenerPorCorreo(correo);
        
        if (profesorOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Correo no encontrado en el sistema");
            return "redirect:/ciclos/verificar-identidad";
        }
        
        // Redirigir a sus ciclos asignados
        return "redirect:/ciclos/mis-ciclos/" + profesorOpt.get().getId();
    }

    @GetMapping("/mis-ciclos/{profesorId}")
    public String verMisCiclos(@PathVariable Long profesorId,
                              Model modelo,
                              Authentication auth) {
        
        // Solo profesores pueden acceder a esta ruta
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_PROFESOR"))) {
            return "redirect:/ciclos";
        }
        
        // Verificar que el profesor existe
        Profesor profesor = profesorService.obtenerPorId(profesorId)
                .orElseThrow(() -> new IllegalArgumentException("Profesor no encontrado"));
        
        // Obtener los ciclos asignados al profesor
        List<Ciclo> ciclosAsignados = cicloService.listarPorProfesor(profesorId);
        
        // Calcular estadísticas
        long ciclosActivos = ciclosAsignados.stream()
                .filter(ciclo -> "Activo".equals(ciclo.getEstado()))
                .count();
        
        modelo.addAttribute("listaCiclos", ciclosAsignados);
        modelo.addAttribute("profesor", profesor);
        modelo.addAttribute("ciclosActivos", ciclosActivos);
        modelo.addAttribute("esProfesorVerificado", true);
        
        return "ciclo/misCiclos";
    }

    @GetMapping("/alumnos/{cicloId}")
    public String verAlumnosDeCiclo(@PathVariable Long cicloId,
                                   Model modelo,
                                   Authentication auth) {
        
        // Solo profesores pueden acceder
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_PROFESOR"))) {
            return "redirect:/ciclos";
        }
        
        // Verificar que el ciclo existe
        Ciclo ciclo = cicloService.obtenerPorId(cicloId)
                .orElseThrow(() -> new IllegalArgumentException("Ciclo no encontrado"));
        
        // Obtener matrículas del ciclo (que contienen los alumnos)
        List<Matricula> matriculas = matriculaService.listarPorCiclo(cicloId);
        
        // Obtener todas las notas de este ciclo
        List<Nota> notasCiclo = notaService.listarPorCiclo(cicloId);
        
        // Agrupar notas por matrícula
        var notasPorMatricula = notasCiclo.stream()
                .collect(Collectors.groupingBy(nota -> nota.getMatricula().getId()));
        
        modelo.addAttribute("ciclo", ciclo);
        modelo.addAttribute("matriculas", matriculas);
        modelo.addAttribute("notasPorMatricula", notasPorMatricula);
        modelo.addAttribute("tiposNota", tipoNotaService.listarTodos());
        
        return "ciclo/alumnosCiclo";
    }

    @PostMapping("/agregar-nota")
    public String agregarNota(@RequestParam("matriculaId") Long matriculaId,
                             @RequestParam("tipoNotaId") Long tipoNotaId,
                             @RequestParam("valor") Double valor,
                             Authentication auth,
                             RedirectAttributes redirectAttributes) {
        
        // Solo profesores pueden agregar notas
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_PROFESOR"))) {
            return "redirect:/ciclos";
        }
        
        try {
            // Validar que la nota esté en el rango correcto
            if (valor < 0 || valor > 20) {
                redirectAttributes.addFlashAttribute("error", "La nota debe estar entre 0 y 20");
                return "redirect:/ciclos/alumnos/" + matriculaId;
            }
            
            // Verificar si ya existe una nota del mismo tipo para esta matrícula
            Matricula matricula = matriculaService.obtenerPorId(matriculaId)
                    .orElseThrow(() -> new IllegalArgumentException("Matrícula no encontrada"));
            
            TipoNota tipoNota = tipoNotaService.obtenerPorId(tipoNotaId)
                    .orElseThrow(() -> new IllegalArgumentException("Tipo de nota no encontrado"));
            
            // Verificar si ya existe una nota de este tipo para esta matrícula
            boolean yaExisteNota = notaService.existeNotaPorMatriculaYTipo(matriculaId, tipoNotaId);
            
            if (yaExisteNota) {
                redirectAttributes.addFlashAttribute("error", 
                    "Ya existe una nota de tipo '" + tipoNota.getNombre() + "' para este alumno. Usa la opción de editar si necesitas modificarla.");
                return "redirect:/ciclos/alumnos/" + matricula.getCiclo().getId();
            }
            
            // Crear y guardar la nota
            Nota nota = new Nota();
            nota.setMatricula(matricula);
            nota.setTipoNota(tipoNota);
            nota.setValor(valor);
            
            notaService.registrar(nota);
            
            // 🔥 NUEVA FUNCIONALIDAD: Verificar si se puede generar certificado
            try {
                // Verificar si el ciclo está cerrado/completado
                if ("Cerrado".equals(matricula.getCiclo().getEstado())) {
                    // Intentar generar certificado automáticamente
                    certificadoService.generarCertificado(matricula);
                    redirectAttributes.addFlashAttribute("success", 
                        "Nota agregada correctamente. ¡Certificado generado automáticamente para " + 
                        matricula.getAlumno().getNombres() + " " + matricula.getAlumno().getApellidos() + "!");
                } else {
                    redirectAttributes.addFlashAttribute("success", 
                        "Nota agregada correctamente para " + matricula.getAlumno().getNombres() + " " + matricula.getAlumno().getApellidos());
                }
            } catch (Exception certError) {
                // Si falla la generación del certificado, solo mostrar advertencia
                redirectAttributes.addFlashAttribute("warning", 
                    "Nota agregada correctamente, pero no se pudo generar el certificado: " + certError.getMessage());
            }
            
            return "redirect:/ciclos/alumnos/" + matricula.getCiclo().getId();
            
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al agregar la nota: " + e.getMessage());
            // En caso de error, intentar obtener el cicloId de otra manera
            try {
                Matricula matricula = matriculaService.obtenerPorId(matriculaId)
                        .orElse(null);
                if (matricula != null) {
                    return "redirect:/ciclos/alumnos/" + matricula.getCiclo().getId();
                }
            } catch (Exception ex) {
                // Si todo falla, redirigir a la verificación
                return "redirect:/ciclos/verificar-identidad";
            }
            return "redirect:/ciclos/verificar-identidad";
        }
    }

    // Métodos para ADMIN/SECRETARIA (gestión completa de ciclos)
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model modelo, Authentication auth) {
        // Solo ADMIN y SECRETARIA pueden crear ciclos
        if (auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_PROFESOR"))) {
            return "redirect:/ciclos/verificar-identidad";
        }
        
        modelo.addAttribute("ciclo", new Ciclo());
        cargarDatosFormulario(modelo);
        return "ciclo/formCiclo";
    }

    @Autowired
    private EmailService emailService;

    @PostMapping("/guardar")
    public String guardarCiclo(@ModelAttribute Ciclo ciclo, Authentication auth, RedirectAttributes redirectAttributes) {
        // Solo ADMIN y SECRETARIA pueden guardar ciclos
        if (auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_PROFESOR"))) {
            return "redirect:/ciclos/verificar-identidad";
        }
        
        try {
            // Guardar el ciclo
            cicloService.registrar(ciclo);
            
            // 🔥 Enviar notificaciones (elige el que necesites)
            
            // Opción 1: A todos (alumnos, profesores y admins)
            emailService.notificarNuevoCicloATodos(ciclo);
                        
            redirectAttributes.addFlashAttribute("success", "Ciclo creado y notificaciones enviadas");
            return "redirect:/ciclos";
            
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error: " + e.getMessage());
            return "redirect:/ciclos/nuevo";
        }
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model modelo, Authentication auth) {
        // Solo ADMIN y SECRETARIA pueden editar ciclos
        if (auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_PROFESOR"))) {
            return "redirect:/ciclos/verificar-identidad";
        }
        
        Ciclo ciclo = cicloService.obtenerPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("ID inválido"));
        modelo.addAttribute("ciclo", ciclo);
        cargarDatosFormulario(modelo);
        return "ciclo/formCiclo";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCiclo(@PathVariable Long id, Authentication auth) {
        // Solo ADMIN puede eliminar ciclos
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ADMIN"))) {
            return "redirect:/ciclos";
        }
        
        cicloService.eliminar(id);
        return "redirect:/ciclos";
    }

    private void cargarDatosFormulario(Model modelo) {
        modelo.addAttribute("horarios", horarioService.listarTodos());
        modelo.addAttribute("profesores", profesorService.listarTodos());
        modelo.addAttribute("niveles", nivelService.listarTodos());
        modelo.addAttribute("modalidades", modalidadService.listarTodos());
        modelo.addAttribute("idiomas", idiomaService.listarTodos());
    }
}