package com.example.Foro.dto.respuesta;

import com.example.Foro.domain.respuesta.Respuesta;

import java.time.LocalDateTime;

public record ListaDatosRespuesta(
        long id,
        String mensaje,
        LocalDateTime fechaCreacion,
        String autor,
        Boolean solucion) {
    public ListaDatosRespuesta(Respuesta r) {
        this(r.getId(), r.getMensaje(), r.getFechaCreacion(),
                r.getAutor().getNombre(), r.getSolucion());
    }
}
