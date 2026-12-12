package com.elitec.matriculaapi.repository;

import com.elitec.matriculaapi.model.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatriculaRepository extends JpaRepository<Matricula, Integer> {
}