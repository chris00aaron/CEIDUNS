package com.ceiduns.controlador;

import com.ceiduns.entidades.Tarifa;
import com.ceiduns.servicio.TarifaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tarifas")
public class TarifaController {

    @Autowired
    private TarifaService tarifaService;

    @GetMapping
    public String listarTarifas(Model modelo) {
        modelo.addAttribute("listaTarifas", tarifaService.listarTodos());
        return "tarifa/tarifas";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model modelo) {
        modelo.addAttribute("tarifa", new Tarifa());
        return "tarifa/formTarifa";
    }

    @PostMapping("/guardar")
    public String guardarTarifa(@ModelAttribute Tarifa tarifa) {
        tarifaService.registrar(tarifa);
        return "redirect:/tarifas";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model modelo) {
        Tarifa tarifa = tarifaService.obtenerPorId(id).orElseThrow(() -> new IllegalArgumentException("ID inválido"));
        modelo.addAttribute("tarifa", tarifa);
        return "tarifa/formTarifa";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarTarifa(@PathVariable Long id) {
        tarifaService.eliminar(id);
        return "redirect:/tarifas";
    }
}
