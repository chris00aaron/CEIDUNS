package com.ceiduns.controlador;

import com.ceiduns.entidades.Horario;
import com.ceiduns.entidades.Aula;
import com.ceiduns.servicio.HorarioService;
import com.ceiduns.servicio.AulaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/horarios")
public class HorarioController {

    @Autowired
    private HorarioService horarioService;

    @Autowired
    private AulaService aulaService;

    @GetMapping
    public String listarHorarios(Model modelo) {
        modelo.addAttribute("listaHorarios", horarioService.listarTodos());
        return "horario/horarios";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model modelo) {
        modelo.addAttribute("horario", new Horario());
        modelo.addAttribute("aulas", aulaService.listarTodos());
        return "horario/formHorario";
    }

    @PostMapping("/guardar")
    public String guardarHorario(@ModelAttribute Horario horario) {
        horarioService.registrar(horario);
        return "redirect:/horarios";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model modelo) {
        Horario horario = horarioService.obtenerPorId(id).orElseThrow(() -> new IllegalArgumentException("ID inválido"));
        modelo.addAttribute("horario", horario);
        modelo.addAttribute("aulas", aulaService.listarTodos());
        return "horario/formHorario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarHorario(@PathVariable Long id) {
        horarioService.eliminar(id);
        return "redirect:/horarios";
    }
}
