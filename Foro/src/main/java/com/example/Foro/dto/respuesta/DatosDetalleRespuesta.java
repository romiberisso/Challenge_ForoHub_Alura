package com.example.Foro.dto.respuesta;

import com.example.Foro.domain.respuesta.Respuesta;

public record DatosDetalleRespuesta(
        Long id,
        String mensaje,
        String autor,
        Long temaId
) {

    public DatosDetalleRespuesta(Respuesta respuesta) {
        this(
                respuesta.getId(),
                respuesta.getMensaje(),
                respuesta.getAutor().getNombre(),
                respuesta.getTema().getId()
        );
    }
}