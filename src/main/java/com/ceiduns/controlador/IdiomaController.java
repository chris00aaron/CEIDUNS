package com.ceiduns.controlador;

import com.ceiduns.entidades.Idioma;
import com.ceiduns.servicio.IdiomaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/idiomas")
public class IdiomaController {

    @Autowired
    private IdiomaService idiomaService;

    @GetMapping
    public String listarIdiomas(Model modelo) {
        modelo.addAttribute("listaIdiomas", idiomaService.listarTodos());
        return "idioma/idiomas";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model modelo) {
        modelo.addAttribute("idioma", new Idioma());
        return "idioma/formIdioma";
    }

    @PostMapping("/guardar")
    public String guardarIdioma(@ModelAttribute Idioma idioma) {
        idiomaService.registrar(idioma);
        return "redirect:/idiomas";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model modelo) {
        Idioma idioma = idiomaService.obtenerPorId(id).orElseThrow(() -> new IllegalArgumentException("ID de idioma inválido"));
        modelo.addAttribute("idioma", idioma);
        return "idioma/formIdioma";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarIdioma(@PathVariable Long id) {
        idiomaService.eliminar(id);
        return "redirect:/idiomas";
    }
}
