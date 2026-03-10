package com.example.Foro.service;

import com.example.Foro.dto.usuario.ListaDatosUsuario;
import com.example.Foro.domain.usuario.Usuario;
import com.example.Foro.dto.usuario.RegistroDatosUsuario;
import com.example.Foro.infra.ReglaNegocioException;
import com.example.Foro.repository.RepositoryUsuario;
import jakarta.transaction.Transactional;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioServ {

    @Autowired
    private RepositoryUsuario usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public ListaDatosUsuario registrar(RegistroDatosUsuario datos) {

        if (usuarioRepository.existsByEmail(datos.email())) {
            throw new ReglaNegocioException("El mail ya se encuentra registrado.");
        }

        String hashPassword = passwordEncoder.encode(datos.password());

        Usuario usuario = new Usuario(
                null,
                datos.nombre(),
                datos.email(),
                hashPassword,
                datos.perfil(),
                true
        );

        usuarioRepository.save(usuario);

        return new ListaDatosUsuario(usuario);
    }

    public @Nullable Page<ListaDatosUsuario> listar(Pageable pageable) {
        return usuarioRepository.findAll(pageable)
                .map(ListaDatosUsuario::new);
    }
}