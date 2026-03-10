package com.example.Foro.service;

import com.example.Foro.domain.curso.Curso;
import com.example.Foro.dto.tema.DatosActualizarTema;
import com.example.Foro.repository.RepositoryCurso;
import com.example.Foro.repository.RepositoryTema;
import com.example.Foro.domain.tema.Tema;
import com.example.Foro.domain.tema.TemaStatus;
import com.example.Foro.repository.RepositoryUsuario;
import com.example.Foro.domain.usuario.Usuario;
import com.example.Foro.dto.tema.DatosDetalleTema;
import com.example.Foro.dto.tema.DatosListaTema;
import com.example.Foro.dto.tema.DatosRegistroTema;
import com.example.Foro.infra.ReglaNegocioException;
import org.springframework.data.domain.Pageable;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TemaServ {

    @Autowired
    private RepositoryTema temaRepository;

    @Autowired
    private RepositoryUsuario usuarioRepository;

    @Autowired
    private RepositoryCurso cursoRepository;

    @Transactional
    public DatosDetalleTema registrar(DatosRegistroTema datos) {

        if (temaRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())) {
            throw new ReglaNegocioException(
                    "Ya existe un tema con el mismo título y mensaje");
        }

        Usuario autor = usuarioRepository.findById(datos.autorId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Usuario no encontrado"));

        Curso curso = cursoRepository.findById(datos.cursoId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Curso no encontrado"));

        Tema tema = new Tema(
                null,
                datos.titulo(),
                datos.mensaje(),
                LocalDateTime.now(),
                TemaStatus.NO_RESPONDIDO,
                autor,
                curso,
                true
        );

        temaRepository.save(tema);

        return new DatosDetalleTema(tema);
    }

    public Page<DatosListaTema> listar(Pageable pageable) {

        return temaRepository
                .findByActivoTrue(pageable)
                .map(DatosListaTema::new);
    }

    public DatosDetalleTema detalle(Long id) {

        Tema tema = buscarActivo(id);

        return new DatosDetalleTema(tema);
    }

    @Transactional
    public DatosDetalleTema actualizar(Long id, DatosActualizarTema datos) {

        Tema tema = buscarActivo(id);

        tema.actualizar(
                datos.titulo(),
                datos.mensaje(),
                datos.status()
        );

        return new DatosDetalleTema(tema);
    }

    @Transactional
    public void eliminar(Long id) {

        Tema tema = buscarActivo(id);

        tema.desactivar();
    }

    private Tema buscarActivo(Long id) {

        return temaRepository.findById(id)
                .filter(Tema::getActivo)
                .orElseThrow(() ->
                        new EntityNotFoundException("Tema no encontrado"));
    }
}