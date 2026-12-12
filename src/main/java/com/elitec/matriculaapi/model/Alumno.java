package com.elitec.matriculaapi.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "Alumno")

@Getter
@Setter

public class Alumno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idalumno")
    private Integer idalumno;

    @Column( name = "nombres")
    private String nombres;

    @Column( name = "apellidos")
    private String apellidos;

    @Column( name = "documento")
    private Integer documento;

    @Column( name = "email")
    private String email;

    @Column( name = "telefono")
    private Integer telefono;

    @Column( name = "estado")
    private Integer estado;

}