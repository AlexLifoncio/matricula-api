package com.elitec.matriculaapi.controller;

import com.elitec.matriculaapi.model.Alumno;
import com.elitec.matriculaapi.repository.AlumnoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/alumno")

public class AlumnoController {
    private final AlumnoRepository repositorio;
    public AlumnoController(AlumnoRepository repositorio) {
        this.repositorio = repositorio;
    }
    @GetMapping
    public List<Alumno> listar() {
        return repositorio.findAll();
    }
    @GetMapping("/{id}")
    public Alumno obtener(@PathVariable Integer id) {
        return repositorio.findById(id).orElse(null);
    }
    @PostMapping
    public Alumno registrar(@RequestBody Alumno datos) {
        datos.setIdalumno(null);
        return repositorio.save(datos);
    }
    @PutMapping("/{id}")
    public Alumno actualizar(@PathVariable Integer id, @RequestBody Alumno datos) {
        Alumno existente = repositorio.findById(id).orElse(null);
        if (existente == null) {
            return null;
        }
        existente.setNombres(datos.getNombres());
        existente.setApellidos(datos.getApellidos());
        existente.setDocumento(datos.getDocumento());
        existente.setEmail(datos.getEmail());
        existente.setTelefono(datos.getTelefono());
        existente.setEstado(datos.getEstado());
        return repositorio.save(existente);
    }
    @DeleteMapping("/{id}")
    public boolean eliminar(@PathVariable Integer id) {
        Alumno existente = repositorio.findById(id).orElse(null);
        if (existente == null) {
            return false;
        }
        repositorio.delete(existente);
        return true;
    }
}