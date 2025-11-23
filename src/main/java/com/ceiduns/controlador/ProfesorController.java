package com.ceiduns.controlador;

import com.ceiduns.entidades.Profesor;
import com.ceiduns.servicio.ProfesorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/profesores")
public class ProfesorController {

    @Autowired
    private ProfesorService profesorService;

    @GetMapping
    public String listarProfesores(Model modelo) {
        modelo.addAttribute("listaProfesores", profesorService.listarTodos());
        return "profesor/profesores";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model modelo) {
        modelo.addAttribute("profesor", new Profesor());
        return "profesor/formProfesor";
    }

    @PostMapping("/guardar")
    public String guardarProfesor(@ModelAttribute Profesor profesor) {
        profesorService.registrar(profesor);
        return "redirect:/profesores";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model modelo) {
        Profesor profesor = profesorService.obtenerPorId(id).orElseThrow(() -> new IllegalArgumentException("ID inválido"));
        modelo.addAttribute("profesor", profesor);
        return "profesor/formProfesor";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarProfesor(@PathVariable Long id) {
        profesorService.eliminar(id);
        return "redirect:/profesores";
    }
}
