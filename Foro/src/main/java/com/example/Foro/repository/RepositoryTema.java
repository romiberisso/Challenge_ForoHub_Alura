package com.example.Foro.repository;

import com.example.Foro.domain.tema.Tema;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoryTema extends JpaRepository<Tema, Long> {

    Page<Tema> findByActivoTrue(Pageable pageable);

    boolean existsByTituloAndMensaje(String titulo, String mensaje);
}