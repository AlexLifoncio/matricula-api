package com.elitec.matriculaapi.controller;

import com.elitec.matriculaapi.model.Curso;
import com.elitec.matriculaapi.repository.CursoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/curso")

public class CursoController {
    private final CursoRepository repositorio;
    public CursoController(CursoRepository repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<Curso> listar() {
        return repositorio.findAll();
    }

    @GetMapping("/{id}")
    public Curso obtener(@PathVariable Integer id) {
        return repositorio.findById(id).orElse(null);
    }

    @PostMapping
    public Curso registrar(@RequestBody Curso datos) {
        datos.setIdcurso(null);
        return repositorio.save(datos);
    }

    @PutMapping("/{id}")
    public Curso actualizar(@PathVariable Integer id, @RequestBody Curso datos) {
        Curso existente = repositorio.findById(id).orElse(null);
        if (existente == null) {
            return null;
        }
        existente.setNombre(datos.getNombre());
        existente.setDescripcion(datos.getDescripcion());
        existente.setCreditos(datos.getCreditos());
        existente.setEstado(datos.getEstado());
        return repositorio.save(existente);
    }

    @DeleteMapping("/{id}")
    public boolean eliminar(@PathVariable Integer id) {
        Curso existente = repositorio.findById(id).orElse(null);
        if (existente == null) {
            return false;
        }
        repositorio.delete(existente);
        return true;
    }
}
