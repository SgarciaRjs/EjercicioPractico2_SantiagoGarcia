package com.medicare.controllers;

import com.medicare.service.CitaMedicaService;
import com.medicare.service.RoleService;
import com.medicare.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final UsuarioService usuarioService;
    private final RoleService roleService;
    private final CitaMedicaService citaMedicaService;

    public HomeController(UsuarioService usuarioService,
                          RoleService roleService,
                          CitaMedicaService citaMedicaService) {
        this.usuarioService = usuarioService;
        this.roleService = roleService;
        this.citaMedicaService = citaMedicaService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("totalUsuarios", usuarioService.listarTodos().size());
        model.addAttribute("totalRoles", roleService.listarTodos().size());
        model.addAttribute("totalCitas", citaMedicaService.listarTodas().size());
        model.addAttribute("totalActivas", citaMedicaService.contarCitasActivas());
        model.addAttribute("titulo", "Inicio");
        return "index";
    }
}
