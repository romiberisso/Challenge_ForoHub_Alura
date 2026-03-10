package com.example.Foro.repository;

import com.example.Foro.domain.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RepositoryUsuario extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail (String email);
    boolean existsByEmail(String email);
}
