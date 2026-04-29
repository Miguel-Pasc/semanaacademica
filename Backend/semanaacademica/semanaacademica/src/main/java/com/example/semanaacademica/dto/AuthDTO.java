package com.example.semanaacademica.dto;

import lombok.*;

public class AuthDTO {

    // Lo que manda el cliente al hacer login
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class LoginRequest {
        private String email;
        private String password;
    }

    // Lo que devuelve el servidor tras un login exitoso
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class LoginResponse {
        private String token;
        private String tipo;      // "Bearer"
        private String email;
        private String nombre;
        private String rol;
    }

    // Para registrar un nuevo usuario (solo el admin lo usará)
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RegisterRequest {
        private String nombre;
        private String email;
        private String password;
        private String rol;       // "ADMIN" o "ESTUDIANTE"
    }
}
