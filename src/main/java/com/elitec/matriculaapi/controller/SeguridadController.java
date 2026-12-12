package com.elitec.matriculaapi.controller;

import com.elitec.matriculaapi.model.Usuario;
import com.elitec.matriculaapi.service.SeguridadService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/seguridad")

public class SeguridadController {

    private final SeguridadService seguridadService;

    public SeguridadController(SeguridadService seguridadService) {
        this.seguridadService = seguridadService;
    }

    @PostMapping("/login")
    public Usuario login(@RequestBody Usuario datos) {
        Usuario encontrado = seguridadService.validarLogin(datos.getLogin(),
                datos.getClave());

            if (encontrado == null) {
                return new Usuario();
        }
        return encontrado;
    }
}
