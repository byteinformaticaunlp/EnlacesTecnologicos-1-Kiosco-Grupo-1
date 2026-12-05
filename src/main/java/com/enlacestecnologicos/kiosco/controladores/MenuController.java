package com.enlacestecnologicos.kiosco.controladores;

import com.enlacestecnologicos.kiosco.modelo.Rol;
import com.enlacestecnologicos.kiosco.repositorios.RolRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.LinkedList;
import java.util.List;

@Controller
public class MenuController {

    private final RolRepository rolRepository;

    public MenuController(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    @GetMapping("/menu")
    public String menu(Model page) {
        List<String> roles = new LinkedList<>();

        rolRepository.findAll().forEach( r ->
                roles.add(r.getRol())
        );
        page.addAttribute("roles",roles);
        return "menu";
    }

}
