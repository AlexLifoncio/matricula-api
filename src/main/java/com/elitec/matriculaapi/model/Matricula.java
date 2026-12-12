package com.elitec.matriculaapi.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "Matricula")

@Getter
@Setter

public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idmatricula")
    private Integer idmatricula;

    @Column(name = "idalumno")
    private Integer idalumno;

    @Column(name = "idcurso")
    private Integer idcurso;

    @Column( name = "fecha_matricula")
    private LocalDate fecha_matricula;

    @Column( name = "ciclo")
    private String ciclo;

    @Column( name = "observaciones")
    private String observaciones;

    @Column( name = "estado")
    private Integer estado;


}