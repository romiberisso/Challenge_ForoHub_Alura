package com.example.Foro.controller;

import com.example.Foro.dto.usuario.ListaDatosUsuario;
import com.example.Foro.dto.usuario.RegistroDatosUsuario;
import com.example.Foro.service.UsuarioServ;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;


@RestController
@RequestMapping("/usuarios")
@Tag(name = "Usuarios", description = "Registro y lista de usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioServ usuarioServ;

    @PostMapping
    @Operation(summary = "Registrar un nuevo usuario (público)")
    public ResponseEntity<ListaDatosUsuario> registrar(
            @RequestBody @Valid RegistroDatosUsuario datos) {

        ListaDatosUsuario usuario = usuarioServ.registrar(datos);

        return ResponseEntity.status(201).body(usuario);
    }

    @GetMapping
    @SecurityRequirement(name = "bearer-key")
    @Operation(summary = "Lista de todos los usuarios (requiere autenticar)")
    public ResponseEntity<Page<ListaDatosUsuario>> listar(
            @PageableDefault(size = 10) Pageable pageable) {

        return ResponseEntity.ok(usuarioServ.listar(pageable));
    }
}