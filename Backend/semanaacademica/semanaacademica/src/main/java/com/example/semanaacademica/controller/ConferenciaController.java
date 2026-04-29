package com.gestor.conferencias.controller;

import com.gestor.conferencias.dto.ConferenciaDTO;
import com.gestor.conferencias.service.ConferenciaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/conferencias")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Ajusta al dominio de tu frontend en producción
public class ConferenciaController {

    private final ConferenciaService conferenciaService;

    // GET /api/conferencias
    // Accesible por ADMIN y ESTUDIANTE (todos los autenticados)
    @GetMapping
    public ResponseEntity<List<ConferenciaDTO.Response>> obtenerTodas() {
        return ResponseEntity.ok(conferenciaService.obtenerTodas());
    }

    // GET /api/conferencias/{id}
    // Accesible por ADMIN y ESTUDIANTE
    @GetMapping("/{id}")
    public ResponseEntity<ConferenciaDTO.Response> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(conferenciaService.obtenerPorId(id));
    }

    // POST /api/conferencias
    // Solo ADMIN
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ConferenciaDTO.Response> crear(@RequestBody ConferenciaDTO.Request request) {
        ConferenciaDTO.Response creada = conferenciaService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    // PUT /api/conferencias/{id}
    // Solo ADMIN
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ConferenciaDTO.Response> actualizar(
            @PathVariable Long id,
            @RequestBody ConferenciaDTO.Request request) {
        return ResponseEntity.ok(conferenciaService.actualizar(id, request));
    }

    // DELETE /api/conferencias/{id}
    // Solo ADMIN
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        conferenciaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
