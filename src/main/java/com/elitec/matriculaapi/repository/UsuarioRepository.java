package com.elitec.matriculaapi.repository;

import com.elitec.matriculaapi.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    Usuario findByLoginAndClave(String login, String clave);
}