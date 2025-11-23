package com.ceiduns.controlador;

import com.ceiduns.entidades.Nivel;
import com.ceiduns.servicio.NivelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/niveles")
public class NivelController {

    @Autowired
    private NivelService nivelService;

    @GetMapping
    public String listarNiveles(Model modelo) {
        modelo.addAttribute("listaNiveles", nivelService.listarTodos());
        return "nivel/niveles";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model modelo) {
        modelo.addAttribute("nivel", new Nivel());
        return "nivel/formNivel";
    }

    @PostMapping("/guardar")
    public String guardarNivel(@ModelAttribute Nivel nivel) {
        nivelService.registrar(nivel);
        return "redirect:/niveles";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model modelo) {
        Nivel nivel = nivelService.obtenerPorId(id).orElseThrow(() -> new IllegalArgumentException("ID de nivel inválido"));
        modelo.addAttribute("nivel", nivel);
        return "nivel/formNivel";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarNivel(@PathVariable Long id) {
        nivelService.eliminar(id);
        return "redirect:/niveles";
    }
}
