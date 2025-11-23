package com.ceiduns.controlador;

import com.ceiduns.entidades.TipoEstudiante;
import com.ceiduns.servicio.TipoEstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tipoestudiantes")
public class TipoEstudianteController {

    @Autowired
    private TipoEstudianteService tipoEstudianteService;

    @GetMapping
    public String listarTipoEstudiantes(Model modelo) {
        modelo.addAttribute("listaTipoEstudiantes", tipoEstudianteService.listarTodos());
        return "tipoestudiante/tipoestudiantes";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model modelo) {
        modelo.addAttribute("tipoEstudiante", new TipoEstudiante());
        return "tipoestudiante/formTipoEstudiante";
    }

    @PostMapping("/guardar")
    public String guardarTipoEstudiante(@ModelAttribute TipoEstudiante tipoEstudiante) {
        tipoEstudianteService.registrar(tipoEstudiante);
        return "redirect:/tipoestudiantes";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model modelo) {
        TipoEstudiante tipo = tipoEstudianteService.obtenerPorId(id)
            .orElseThrow(() -> new IllegalArgumentException("ID inválido"));
        modelo.addAttribute("tipoEstudiante", tipo);
        return "tipoestudiante/formTipoEstudiante";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarTipoEstudiante(@PathVariable Long id) {
        tipoEstudianteService.eliminar(id);
        return "redirect:/tipoestudiantes";
    }
}
