package com.example.Foro.dto.usuario;

import com.example.Foro.domain.usuario.Usuario;
import com.example.Foro.domain.usuario.Perfil;

public record ListaDatosUsuario(
        Long id,
        String nombre,
        String email,
        Perfil perfil
) {
    public ListaDatosUsuario(Usuario u) {
        this(
                u.getId(),
                u.getNombre(),
                u.getEmail(),
                u.getPerfil()
        );
    }
}