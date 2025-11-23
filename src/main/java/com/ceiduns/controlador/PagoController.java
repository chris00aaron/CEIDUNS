package com.ceiduns.controlador;

import com.ceiduns.entidades.Alumno;
import com.ceiduns.entidades.Pago;
import com.ceiduns.entidades.Tarifa;
import com.ceiduns.servicio.AlumnoService;
import com.ceiduns.servicio.PagoService;
import com.ceiduns.servicio.TarifaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Collections;

@Controller
@RequestMapping("/pagos")
public class PagoController {

    @Autowired
    private PagoService pagoService;
    
    @Autowired
    private AlumnoService alumnoService;
    
    @Autowired
    private TarifaService tarifaService;

    @GetMapping
    public String listarPagos(Model modelo, Authentication auth) {
        // Si es ALUMNO, debe verificar su email primero
        if (auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/pagos/verificar-identidad";
        }
        
        // ADMIN y SECRETARIA ven todos los pagos
        modelo.addAttribute("listaPagos", pagoService.listarTodos());
        return "pago/pagos";
    }

    @GetMapping("/verificar-identidad")
    public String mostrarVerificacionIdentidad(Authentication auth) {
        // Solo alumnos pueden acceder aquí
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/pagos";
        }
        return "pago/verificarIdentidad";
    }

    @PostMapping("/verificar-identidad")
    public String procesarVerificacionIdentidad(@RequestParam("email") String email, 
                                              RedirectAttributes redirectAttributes,
                                              Authentication auth) {
        
        // Solo alumnos pueden usar esta funcionalidad
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/pagos";
        }
        
        // Buscar alumno por email
        var alumnoOpt = alumnoService.obtenerPorEmail(email);
        
        if (alumnoOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Email no encontrado en el sistema");
            return "redirect:/pagos/verificar-identidad";
        }
        
        // Guardar el ID del alumno en la sesión y redirigir a sus pagos
        return "redirect:/pagos/mis-pagos/" + alumnoOpt.get().getId();
    }

    @GetMapping("/mis-pagos/{alumnoId}")
    public String verMisPagos(@PathVariable Long alumnoId, 
                             Model modelo, 
                             Authentication auth) {
        
        // Solo alumnos pueden acceder a esta ruta
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/pagos";
        }
        
        // Verificar que el alumno existe
        Alumno alumno = alumnoService.obtenerPorId(alumnoId)
                .orElseThrow(() -> new IllegalArgumentException("Alumno no encontrado"));
        
        // Obtener los pagos del alumno
        modelo.addAttribute("listaPagos", pagoService.listarPorAlumno(alumnoId));
        modelo.addAttribute("alumno", alumno);
        modelo.addAttribute("esAlumnoVerificado", true);
        
        return "pago/misPagos";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioPago(@RequestParam(value = "alumnoId", required = false) Long alumnoId,
                                       Model modelo, 
                                       Authentication auth) {
        
        if (auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            // Los alumnos necesitan tener un alumnoId verificado
            if (alumnoId == null) {
                return "redirect:/pagos/verificar-identidad";
            }
            
            // Verificar que el alumno existe
            Alumno alumno = alumnoService.obtenerPorId(alumnoId)
                    .orElseThrow(() -> new IllegalArgumentException("Alumno no encontrado"));
            
            return mostrarFormularioCompleto(modelo, alumno);
        }
        
        // Para ADMIN y SECRETARIA, mostrar el formulario directo
        return mostrarFormularioCompleto(modelo, null);
    }

    @PostMapping("/verificar-email")
    public String verificarEmail(@RequestParam("email") String email, 
                                RedirectAttributes redirectAttributes,
                                Authentication auth) {
        
        // Solo alumnos pueden usar esta funcionalidad
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/pagos/nuevo";
        }
        
        // Buscar alumno por email
        var alumnoOpt = alumnoService.obtenerPorEmail(email);
        
        if (alumnoOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Email no encontrado en el sistema");
            return "redirect:/pagos/nuevo";
        }
        
        // Redirigir al formulario con el ID del alumno
        return "redirect:/pagos/nuevo-con-alumno/" + alumnoOpt.get().getId();
    }

    @GetMapping("/nuevo-con-alumno/{alumnoId}")
    public String mostrarFormularioConAlumno(@PathVariable Long alumnoId, 
                                           Model modelo, 
                                           Authentication auth) {
        
        // Solo alumnos pueden acceder a esta ruta
        if (!auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ALUMNO"))) {
            return "redirect:/pagos/nuevo";
        }
        
        // Verificar que el alumno existe
        Alumno alumno = alumnoService.obtenerPorId(alumnoId)
                .orElseThrow(() -> new IllegalArgumentException("Alumno no encontrado"));
        
        return mostrarFormularioCompleto(modelo, alumno);
    }

    private String mostrarFormularioCompleto(Model modelo, Alumno alumnoSeleccionado) {
        Pago pago = new Pago();
        modelo.addAttribute("pago", pago);
        
        if (alumnoSeleccionado != null) {
            // Alumno específico (viene de verificación)
            modelo.addAttribute("alumnos", Collections.singletonList(alumnoSeleccionado));
            modelo.addAttribute("alumnoFijo", true);
            pago.setAlumno(alumnoSeleccionado);
        } else {
            // Todos los alumnos (ADMIN/SECRETARIA)
            modelo.addAttribute("alumnos", alumnoService.listarTodos());
            modelo.addAttribute("alumnoFijo", false);
        }
        
        modelo.addAttribute("tarifas", tarifaService.listarTodos());
        return "pago/formPago";
    }

    @PostMapping("/guardar")
    public String guardarPago(@ModelAttribute Pago pago, Authentication auth) {
        
        // Buscar y validar Alumno
        Alumno alumno = alumnoService.obtenerPorId(pago.getAlumno().getId())
                .orElseThrow(() -> new IllegalArgumentException("Alumno no encontrado"));
        pago.setAlumno(alumno);
        
        // Buscar y validar Tarifa
        Tarifa tarifa = tarifaService.obtenerPorId(pago.getTarifa().getId())
                .orElseThrow(() -> new IllegalArgumentException("Tarifa no encontrada"));
        pago.setTarifa(tarifa);
        
        pagoService.registrar(pago);
        return "redirect:/pagos";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model modelo, Authentication auth) {
        Pago pago = pagoService.obtenerPorId(id)
                    .orElseThrow(() -> new IllegalArgumentException("ID inválido"));
        
        modelo.addAttribute("pago", pago);
        modelo.addAttribute("alumnos", alumnoService.listarTodos());
        modelo.addAttribute("tarifas", tarifaService.listarTodos());
        modelo.addAttribute("alumnoFijo", false);
        
        return "pago/formPago";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarPago(@PathVariable Long id) {
        pagoService.eliminar(id);
        return "redirect:/pagos";
    }
}