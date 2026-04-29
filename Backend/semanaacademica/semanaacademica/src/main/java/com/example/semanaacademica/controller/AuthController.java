package com.example.semanaacademica.controller;

import com.example.semanaacademica.dto.AuthDTO;
import com.example.semanaacademica.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    // POST /api/auth/login
    // Público: cualquiera puede intentar hacer login
    @PostMapping("/login")
    public ResponseEntity<AuthDTO.LoginResponse> login(@RequestBody AuthDTO.LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    // POST /api/auth/registrar
    // Solo ADMIN puede registrar nuevos usuarios
    @PostMapping("/registrar")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AuthDTO.LoginResponse> registrar(@RequestBody AuthDTO.RegisterRequest request) {
        return ResponseEntity.ok(authService.registrar(request));
    }
}
