package com.ceiduns.controlador;

import com.ceiduns.entidades.TipoNota;
import com.ceiduns.servicio.TipoNotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tiponotas")
public class TipoNotaController {

    @Autowired
    private TipoNotaService tipoNotaService;

    @GetMapping
    public String listarTiposNota(Model modelo) {
        modelo.addAttribute("listaTiposNota", tipoNotaService.listarTodos());
        return "tiponota/tiposnota";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model modelo) {
        modelo.addAttribute("tipoNota", new TipoNota());
        return "tiponota/formTipoNota";
    }

    @PostMapping("/guardar")
    public String guardarTipoNota(@ModelAttribute TipoNota tipoNota) {
        tipoNotaService.registrar(tipoNota);
        return "redirect:/tiponotas";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model modelo) {
        TipoNota tipoNota = tipoNotaService.obtenerPorId(id)
            .orElseThrow(() -> new IllegalArgumentException("ID inválido"));
        modelo.addAttribute("tipoNota", tipoNota);
        return "tiponota/formTipoNota";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarTipoNota(@PathVariable Long id) {
        tipoNotaService.eliminar(id);
        return "redirect:/tiponotas";
    }
}
