package com.enlacestecnologicos.kiosco.controladores;

import com.enlacestecnologicos.kiosco.servicios.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegistroController {

    private final UsuarioService usuarioService;

    public RegistroController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/registrar")
    public String registrar() {
        return "registro";
    }

    @PostMapping("/registrar")
    public String registrarUsuario(@RequestParam String nombre,@RequestParam String pin,@RequestParam String rol) {
        usuarioService.registrarUsuario(nombre,pin,rol);
        return "redirect:/login";
    }

}
