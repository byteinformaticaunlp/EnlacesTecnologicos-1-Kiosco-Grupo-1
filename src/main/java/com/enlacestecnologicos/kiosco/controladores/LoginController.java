package com.enlacestecnologicos.kiosco.controladores;

import com.enlacestecnologicos.kiosco.servicios.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.LinkedList;
import java.util.List;

@Controller
public class LoginController{

    private final UsuarioService usuarioService;

    public LoginController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/login")
    public String login(Model page) {
        List<String> nombres = new LinkedList<>();
        usuarioService.listarUsuario().forEach(c -> {
            nombres.add(c.getNombre());
        });
        page.addAttribute("nombres", nombres);
        return "login";
    }
}