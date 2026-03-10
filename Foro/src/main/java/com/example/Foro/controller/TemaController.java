package com.example.Foro.controller;

import com.example.Foro.dto.tema.DatosActualizarTema;
import com.example.Foro.dto.tema.DatosDetalleTema;
import com.example.Foro.dto.tema.DatosListaTema;
import com.example.Foro.dto.tema.DatosRegistroTema;
import com.example.Foro.domain.usuario.Usuario;
import com.example.Foro.service.TemaServ;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import java.net.URI;



@RestController
@RequestMapping("/temas")
@SecurityRequirement(name = "bearer-key")
@Tag(name = "Temas", description = "CRUD completo de temas en el foro")
public class TemaController {

    @Autowired
    private TemaServ temaServ;

    @PostMapping
    @Operation(summary = "Crear un tema nuevo")
    public ResponseEntity<DatosDetalleTema> registrar(
            @RequestBody @Valid DatosRegistroTema datos,
            @AuthenticationPrincipal Usuario usuario,
            UriComponentsBuilder uriBuilder) {

        DatosDetalleTema detalle = temaServ.registrar(datos);

        URI uri = uriBuilder
                .path("/temas/{id}")
                .buildAndExpand(detalle.id())
                .toUri();

        return ResponseEntity.created(uri).body(detalle);
    }

    @GetMapping
    @Operation(summary = "Lista todos los tópicos activos (paginado)")
    public ResponseEntity<Page<DatosListaTema>> listar(
            @PageableDefault(size = 10, sort = "fechaCreacion",
                    direction = Sort.Direction.ASC)
            Pageable pageable) {

        return ResponseEntity.ok(temaServ.listar(pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener detalle de un tema por ID")
    public ResponseEntity<DatosDetalleTema> detalle(@PathVariable Long id) {

        return ResponseEntity.ok(temaServ.detalle(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un tema")
    public ResponseEntity<DatosDetalleTema> actualizar(
            @PathVariable Long id,
            @RequestBody @Valid DatosActualizarTema datos) {

        return ResponseEntity.ok(temaServ.actualizar(id, datos));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un tema (desactivar)")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        temaServ.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}