package com.ceiduns.controlador;

import com.ceiduns.entidades.Alumno;
import com.ceiduns.entidades.TipoEstudiante;
import com.ceiduns.servicio.AlumnoService;
import com.ceiduns.servicio.TipoEstudianteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/alumnos")
public class AlumnoController {

    @Autowired
    private AlumnoService alumnoService;

    @Autowired
    private TipoEstudianteService tipoEstudianteService;

    @GetMapping
    public String listarAlumnos(Model modelo) {
        modelo.addAttribute("alumnos", alumnoService.listarTodos());
        return "alumno/alumnos"; // → alumnos.html
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioRegistro(Model modelo) {
        modelo.addAttribute("alumno", new Alumno());
        modelo.addAttribute("tipos", tipoEstudianteService.listarTodos());
        return "alumno/formAlumno"; // → formAlumno.html
    }

    @PostMapping("/guardar")
    public String guardarAlumno(@ModelAttribute Alumno alumno,
                                @RequestParam("tipoEstudiante.id") Long tipoEstudianteId) {
        TipoEstudiante tipo = tipoEstudianteService.obtenerPorId(tipoEstudianteId).orElseThrow();
        alumno.setTipoEstudiante(tipo);
        alumnoService.registrar(alumno);
        return "redirect:/alumnos";
    }


    @GetMapping("/editar/{id}")
    public String mostrarFormularioEdicion(@PathVariable Long id, Model modelo) {
        Alumno alumno = alumnoService.obtenerPorId(id).orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
        modelo.addAttribute("alumno", alumno);
        modelo.addAttribute("tipos", tipoEstudianteService.listarTodos());
        return "alumno/formAlumno";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarAlumno(@PathVariable Long id) {
        alumnoService.eliminar(id);
        return "redirect:/alumnos";
    }
}
