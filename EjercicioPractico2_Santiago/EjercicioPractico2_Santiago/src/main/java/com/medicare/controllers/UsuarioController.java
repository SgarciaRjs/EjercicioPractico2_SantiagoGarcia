package com.medicare.controllers;

import com.medicare.domain.Role;
import com.medicare.domain.Usuario;
import com.medicare.repository.RoleRepository;
import com.medicare.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final RoleRepository roleRepository;

    public UsuarioController(UsuarioService usuarioService, RoleRepository roleRepository) {
        this.usuarioService = usuarioService;
        this.roleRepository = roleRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", usuarioService.listarTodos());
        return "usuarios/lista";
    }

    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        model.addAttribute("usuario", usuarioService.buscarPorId(id));
        return "usuarios/detalle";
    }

    @GetMapping("/nuevo")
    public String nuevoFormulario(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("roles", roleRepository.findAll());
        return "usuarios/formulario";
    }

    @PostMapping("/nuevo")
    public String crear(@ModelAttribute Usuario usuario,
                        @RequestParam(name = "role.id", required = false) Long roleId,
                        RedirectAttributes ra) {
        asignarRole(usuario, roleId);
        usuarioService.crear(usuario);
        ra.addFlashAttribute("exito", "Usuario creado y correo de bienvenida enviado.");
        return "redirect:/usuarios";
    }

    @GetMapping("/{id}/editar")
    public String editarFormulario(@PathVariable Long id, Model model) {
        model.addAttribute("usuario", usuarioService.buscarPorId(id));
        model.addAttribute("roles", roleRepository.findAll());
        return "usuarios/formulario";
    }

    @PostMapping("/{id}/editar")
    public String actualizar(@PathVariable Long id,
                             @ModelAttribute Usuario usuario,
                             @RequestParam(name = "role.id", required = false) Long roleId,
                             RedirectAttributes ra) {
        asignarRole(usuario, roleId);
        usuarioService.actualizar(id, usuario);
        ra.addFlashAttribute("exito", "Usuario actualizado correctamente.");
        return "redirect:/usuarios";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes ra) {
        usuarioService.eliminar(id);
        ra.addFlashAttribute("exito", "Usuario eliminado correctamente.");
        return "redirect:/usuarios";
    }

    private void asignarRole(Usuario usuario, Long roleId) {
        if (roleId != null) {
            Role role = roleRepository.findById(roleId)
                    .orElseThrow(() -> new IllegalArgumentException("Rol no encontrado: " + roleId));
            usuario.setRole(role);
        }
    }
}
