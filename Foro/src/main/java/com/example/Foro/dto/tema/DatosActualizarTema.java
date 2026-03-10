package com.example.Foro.dto.tema;

import com.example.Foro.domain.tema.TemaStatus;

public record DatosActualizarTema(
        String titulo,
        String mensaje,
        TemaStatus status) {
}
