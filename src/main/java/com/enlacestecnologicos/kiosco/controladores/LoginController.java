package com.enlacestecnologicos.kiosco.controladores;

import com.enlacestecnologicos.kiosco.modelo.Usuario;
import com.enlacestecnologicos.kiosco.servicios.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
        cargarNombres(page);
        return "login";
    }

    @PostMapping("/login")
    public String formLogin(Model page,@RequestParam String nombre,@RequestParam String pin) {
        Usuario u = usuarioService.autenticar(nombre,pin);

        if (u == null) {
            cargarNombres(page);
            page.addAttribute("error","El PIN es incorrecto");
            return "login";
        }

        return "redirect:/menu";

    }

    private void cargarNombres(Model page) {
        List<String> nombres = new LinkedList<>();
        usuarioService.listarUsuario().forEach(c -> {
            nombres.add(c.getNombre());
        });
        page.addAttribute("nombres", nombres);
    }
}