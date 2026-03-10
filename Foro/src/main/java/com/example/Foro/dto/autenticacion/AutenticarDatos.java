package com.example.Foro.dto.autenticacion;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record AutenticarDatos(
        @NotBlank @Email String email,
        @NotBlank String password) {
}
