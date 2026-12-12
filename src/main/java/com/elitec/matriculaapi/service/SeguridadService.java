package com.elitec.matriculaapi.service;

import com.elitec.matriculaapi.model.Usuario;
import com.elitec.matriculaapi.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service

public class SeguridadService {

    private final UsuarioRepository usuarioRepository;

    public SeguridadService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario validarLogin(String login, String clave) {
        return usuarioRepository.findByLoginAndClave(login, clave);
    }
}
