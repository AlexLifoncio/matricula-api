package com.elitec.matriculaapi.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "Curso")

@Getter
@Setter

public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idcursp")
    private Integer idcurso;

    @Column( name = "nombre")
    private String nombre;

    @Column( name = "descripcion")
    private String descripcion;

    @Column( name = "creditos")
    private Integer creditos;

    @Column ( name = "estado")
    private Integer estado;

}