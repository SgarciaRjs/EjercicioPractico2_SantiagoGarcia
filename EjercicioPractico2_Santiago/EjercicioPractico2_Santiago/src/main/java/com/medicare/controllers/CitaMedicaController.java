package com.medicare.controllers;

import com.medicare.domain.CitaMedica;
import com.medicare.service.CitaMedicaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/citas")
public class CitaMedicaController {

    private final CitaMedicaService citaMedicaService;

    public CitaMedicaController(CitaMedicaService citaMedicaService) {
        this.citaMedicaService = citaMedicaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("citas", citaMedicaService.listarTodas());
        return "citas/lista";
    }

    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        model.addAttribute("cita", citaMedicaService.buscarPorId(id));
        return "citas/detalle";
    }

    @GetMapping("/nueva")
    public String nuevoFormulario(Model model) {
        model.addAttribute("cita", new CitaMedica());
        return "citas/formulario";
    }

    @PostMapping("/nueva")
    public String crear(@ModelAttribute CitaMedica cita, RedirectAttributes ra) {
        citaMedicaService.crear(cita);
        ra.addFlashAttribute("exito", "Cita médica creada correctamente.");
        return "redirect:/citas";
    }

    @GetMapping("/{id}/editar")
    public String editarFormulario(@PathVariable Long id, Model model) {
        model.addAttribute("cita", citaMedicaService.buscarPorId(id));
        return "citas/formulario";
    }

    @PostMapping("/{id}/editar")
    public String actualizar(@PathVariable Long id,
                             @ModelAttribute CitaMedica cita,
                             RedirectAttributes ra) {
        citaMedicaService.actualizar(id, cita);
        ra.addFlashAttribute("exito", "Cita médica actualizada correctamente.");
        return "redirect:/citas";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes ra) {
        citaMedicaService.eliminar(id);
        ra.addFlashAttribute("exito", "Cita médica eliminada correctamente.");
        return "redirect:/citas";
    }
}
