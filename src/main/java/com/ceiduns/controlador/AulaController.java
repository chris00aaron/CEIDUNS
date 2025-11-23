package com.ceiduns.controlador;

import com.ceiduns.entidades.Aula;
import com.ceiduns.servicio.AulaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/aulas")
public class AulaController {

    @Autowired
    private AulaService aulaService;

    @GetMapping
    public String listarAulas(Model modelo) {
        modelo.addAttribute("listaAulas", aulaService.listarTodos());
        return "aula/aulas";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model modelo) {
        modelo.addAttribute("aula", new Aula());
        return "aula/formAula";
    }

    @PostMapping("/guardar")
    public String guardarAula(@ModelAttribute Aula aula) {
        aulaService.registrar(aula);
        return "redirect:/aulas";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model modelo) {
        Aula aula = aulaService.obtenerPorId(id).orElseThrow(() -> new IllegalArgumentException("ID de aula inválido"));
        modelo.addAttribute("aula", aula);
        return "aula/formAula";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarAula(@PathVariable Long id) {
        aulaService.eliminar(id);
        return "redirect:/aulas";
    }
}
