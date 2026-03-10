package com.example.Foro.dto.respuesta;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record registroDatosRespuesta(
        @NotBlank String mensaje,
        @NotNull Long   topicoId,
        @NotNull  Long   autorId
) {}