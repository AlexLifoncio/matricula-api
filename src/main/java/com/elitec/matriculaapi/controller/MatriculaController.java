package com.elitec.matriculaapi.controller;
import com.elitec.matriculaapi.model.Matricula;
import com.elitec.matriculaapi.repository.MatriculaRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/matricula")
public class MatriculaController {
    private final MatriculaRepository repositorio;
    public MatriculaController(MatriculaRepository repositorio) {
        this.repositorio = repositorio;
    }
    @GetMapping
    public List<Matricula> listar() {
        return repositorio.findAll();
    }
    @GetMapping("/{id}")
    public Matricula obtener(@PathVariable Integer id) {
        return repositorio.findById(id).orElse(null);
    }
    @PostMapping
    public Matricula registrar(@RequestBody Matricula datos) {
        datos.setIdmatricula(null);
        return repositorio.save(datos);
    }
    @PutMapping("/{id}")
    public Matricula actualizar(@PathVariable Integer id, @RequestBody Matricula
            datos) {
        Matricula existente = repositorio.findById(id).orElse(null);
        if (existente == null) {
            return null;
        }
        existente.setIdalumno(datos.getIdalumno());
        existente.setIdcurso(datos.getIdcurso());
        existente.setFecha_matricula(datos.getFecha_matricula());
        existente.setCiclo(datos.getCiclo());
        existente.setObservaciones(datos.getObservaciones());
        existente.setEstado(datos.getEstado());
        return repositorio.save(existente);
    }
    @DeleteMapping("/{id}")
    public boolean eliminar(@PathVariable Integer id) {
        Matricula existente = repositorio.findById(id).orElse(null);
        if (existente == null) {
            return false;
        }
        repositorio.delete(existente);
        return true;
    }
}