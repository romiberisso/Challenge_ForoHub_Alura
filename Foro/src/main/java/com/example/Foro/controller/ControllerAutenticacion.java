package com.example.Foro.controller;


import com.example.Foro.domain.usuario.Usuario;
import com.example.Foro.dto.autenticacion.AutenticarDatos;
import com.example.Foro.dto.autenticacion.TokenDatos;
import com.example.Foro.infra.seguridad.ServicioToken;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/login")
@Tag(name = "Autenticación", description = "Generar el token JWT para acceder a la API")
public class ControllerAutenticacion {

    private final AuthenticationManager authenticationManager;
    private final ServicioToken servicioToken;

    public ControllerAutenticacion (AuthenticationManager authenticationManager,
                                   ServicioToken servicioToken) {
        this.authenticationManager = authenticationManager;
        this.servicioToken = servicioToken;
    }

    @PostMapping
    @Operation(summary = "Login - obtener token JWT")
    public ResponseEntity<TokenDatos> autenticar(
            @RequestBody @Valid AutenticarDatos datos) {

        var authToken = new UsernamePasswordAuthenticationToken(
                datos.email(),
                datos.password());

        var authentication = authenticationManager.authenticate(authToken);

        var token = servicioToken.generarToken(
                (Usuario) authentication.getPrincipal());

        return ResponseEntity.ok(new TokenDatos(token));
    }
}