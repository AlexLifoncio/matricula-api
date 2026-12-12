package com.elitec.matriculaapi.repository;

import com.elitec.matriculaapi.model.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlumnoRepository extends JpaRepository<Alumno, Integer> {
}