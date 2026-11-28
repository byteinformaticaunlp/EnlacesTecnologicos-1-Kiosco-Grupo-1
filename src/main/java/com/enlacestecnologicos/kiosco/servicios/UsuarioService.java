package com.enlacestecnologicos.kiosco.servicios;

import com.enlacestecnologicos.kiosco.modelo.Usuario;
import com.enlacestecnologicos.kiosco.repositorios.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listarUsuario() {
        return usuarioRepository.findAll();
    }
}
