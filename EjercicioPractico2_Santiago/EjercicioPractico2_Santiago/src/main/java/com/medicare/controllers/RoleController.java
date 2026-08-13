package com.medicare.controllers;

import com.medicare.domain.Role;
import com.medicare.service.RoleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("roles", roleService.listarTodos());
        return "roles/lista";
    }

    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        model.addAttribute("role", roleService.buscarPorId(id));
        return "roles/detalle";
    }

    @GetMapping("/nuevo")
    public String nuevoFormulario(Model model) {
        model.addAttribute("role", new Role());
        return "roles/formulario";
    }

    @PostMapping("/nuevo")
    public String crear(@ModelAttribute Role role, RedirectAttributes ra) {
        try {
            roleService.crear(role);
            ra.addFlashAttribute("exito", "Rol creado correctamente.");
        } catch (IllegalArgumentException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/roles";
    }

    @GetMapping("/{id}/editar")
    public String editarFormulario(@PathVariable Long id, Model model) {
        model.addAttribute("role", roleService.buscarPorId(id));
        return "roles/formulario";
    }

    @PostMapping("/{id}/editar")
    public String actualizar(@PathVariable Long id,
                             @ModelAttribute Role role,
                             RedirectAttributes ra) {
        try {
            roleService.actualizar(id, role);
            ra.addFlashAttribute("exito", "Rol actualizado correctamente.");
        } catch (IllegalArgumentException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/roles";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes ra) {
        try {
            roleService.eliminar(id);
            ra.addFlashAttribute("exito", "Rol eliminado correctamente.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "No se puede eliminar un rol con usuarios asignados.");
        }
        return "redirect:/roles";
    }
}
