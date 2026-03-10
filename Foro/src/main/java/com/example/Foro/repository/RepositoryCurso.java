package com.example.Foro.repository;

import com.example.Foro.domain.curso.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoryCurso extends JpaRepository<Curso, Long> {
}
