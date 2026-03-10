package com.example.Foro.dto.tema;

import com.example.Foro.domain.tema.Tema;
import com.example.Foro.domain.tema.TemaStatus;

import java.time.LocalDateTime;

public record DatosListaTema(
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        TemaStatus status,
        String autor,
        String curso) {

    public DatosListaTema(Tema t) {
        this(t.getId(), t.getTitulo(), t.getMensaje(),
                t.getFechaCreacion(), t.getStatus(),
                t.getAutor().getNombre(), t.getCurso().getNombre());
    }
}
