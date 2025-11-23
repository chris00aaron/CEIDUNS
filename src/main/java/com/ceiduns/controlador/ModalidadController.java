package com.ceiduns.controlador;

import com.ceiduns.entidades.Modalidad;
import com.ceiduns.servicio.ModalidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/modalidades")
public class ModalidadController {

    @Autowired
    private ModalidadService modalidadService;

    @GetMapping
    public String listarModalidades(Model modelo) {
        modelo.addAttribute("listaModalidades", modalidadService.listarTodos());
        return "modalidad/modalidades";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model modelo) {
        modelo.addAttribute("modalidad", new Modalidad());
        return "modalidad/formModalidad";
    }

    @PostMapping("/guardar")
    public String guardarModalidad(@ModelAttribute Modalidad modalidad) {
        modalidadService.registrar(modalidad);
        return "redirect:/modalidades";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model modelo) {
        Modalidad modalidad = modalidadService.obtenerPorId(id).orElseThrow(() -> new IllegalArgumentException("ID de modalidad inválido"));
        modelo.addAttribute("modalidad", modalidad);
        return "modalidad/formModalidad";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarModalidad(@PathVariable Long id) {
        modalidadService.eliminar(id);
        return "redirect:/modalidades";
    }
}
