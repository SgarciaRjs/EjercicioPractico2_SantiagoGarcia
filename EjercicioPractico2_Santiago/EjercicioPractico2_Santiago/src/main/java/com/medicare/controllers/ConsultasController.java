package com.medicare.controllers;

import com.medicare.service.CitaMedicaService;
import com.medicare.service.UsuarioService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/consultas")
public class ConsultasController {

    private final CitaMedicaService citaMedicaService;
    private final UsuarioService usuarioService;

    public ConsultasController(CitaMedicaService citaMedicaService, UsuarioService usuarioService) {
        this.citaMedicaService = citaMedicaService;
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String busquedas(Model model) {
        model.addAttribute("totalActivas", citaMedicaService.contarCitasActivas());
        return "consultas/busqueda";
    }

    @GetMapping("/por-estado")
    public String porEstado(@RequestParam(defaultValue = "true") boolean activa, Model model) {
        model.addAttribute("resultados", citaMedicaService.buscarPorEstado(activa));
        model.addAttribute("tipoBusqueda", "Citas " + (activa ? "Activas" : "Inactivas"));
        model.addAttribute("totalActivas", citaMedicaService.contarCitasActivas());
        model.addAttribute("activaSeleccionada", activa);
        return "consultas/busqueda";
    }

    @GetMapping("/por-fechas")
    public String porFechas(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime hasta,
            Model model) {
        model.addAttribute("resultados", citaMedicaService.buscarPorRangoFechas(desde, hasta));
        model.addAttribute("tipoBusqueda", "Citas entre " + desde.toLocalDate() + " y " + hasta.toLocalDate());
        model.addAttribute("totalActivas", citaMedicaService.contarCitasActivas());
        model.addAttribute("desdeVal", desde);
        model.addAttribute("hastaVal", hasta);
        return "consultas/busqueda";
    }

    @GetMapping("/por-especialidad")
    public String porEspecialidad(@RequestParam String especialidad, Model model) {
        model.addAttribute("resultados", citaMedicaService.buscarPorEspecialidad(especialidad));
        model.addAttribute("tipoBusqueda", "Citas con especialidad: \"" + especialidad + "\"");
        model.addAttribute("totalActivas", citaMedicaService.contarCitasActivas());
        model.addAttribute("especialidadVal", especialidad);
        return "consultas/busqueda";
    }

    @GetMapping("/usuarios-por-rol")
    public String usuariosPorRol(@RequestParam String rol, Model model) {
        model.addAttribute("usuariosResultados", usuarioService.buscarPorRol(rol));
        model.addAttribute("tipoBusqueda", "Usuarios con rol: " + rol.toUpperCase());
        model.addAttribute("totalActivas", citaMedicaService.contarCitasActivas());
        model.addAttribute("rolVal", rol);
        return "consultas/busqueda";
    }
}
