package com.example.Foro.service;

import com.example.Foro.domain.respuesta.Respuesta;
import com.example.Foro.domain.tema.Tema;
import com.example.Foro.domain.usuario.Usuario;
import com.example.Foro.dto.respuesta.DatosDetalleRespuesta;
import com.example.Foro.dto.respuesta.DatosRegistroRespuesta;
import com.example.Foro.repository.RepositoryRespuesta;
import com.example.Foro.repository.RepositoryTema;
import com.example.Foro.repository.RepositoryUsuario;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RespuestaServ {
    @Autowired
    private RepositoryRespuesta respuestaRepo;
    @Autowired
    private RepositoryTema temaRepo;
    @Autowired
    private RepositoryUsuario usuarioRepo;

    @Transactional
    public DatosDetalleRespuesta registrar(DatosRegistroRespuesta datos) {

        Tema tema = temaRepo.findById(datos.temaId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Tema no encontrado"));

        Usuario autor = usuarioRepo.findById(datos.autorId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Usuario no encontrado"));

        Respuesta respuesta = new Respuesta(
                null,
                datos.mensaje(),
                tema,
                null,
                autor,
                false,
                true
        );

        respuestaRepo.save(respuesta);
        return new DatosDetalleRespuesta(respuesta);
    }
}