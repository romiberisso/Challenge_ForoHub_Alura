package com.example.Foro.controller;


import com.example.Foro.dto.respuesta.DatosDetalleRespuesta;
import com.example.Foro.dto.respuesta.DatosRegistroRespuesta;
import com.example.Foro.service.RespuestaServ;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/respuestas")
@SecurityRequirement(name = "bearer-key")
@Tag(name = "Respuesta", description = "Crear respuesta en temas")
public class RespuestaController {

    @Autowired
    private RespuestaServ respuestaService;

    @PostMapping
    @Operation(summary = "Registrar una respuesta en un tema")
    public ResponseEntity<DatosDetalleRespuesta> registrar(
            @RequestBody @Valid DatosRegistroRespuesta datos) {

        return ResponseEntity.ok(respuestaService.registrar(datos));
    }

   }
