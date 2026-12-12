package com.elitec.matriculaapi.repository;

import com.elitec.matriculaapi.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Integer> {
}