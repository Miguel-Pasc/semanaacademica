package com.gestor.conferencias.dto;

import lombok.*;

public class ConferencistaDTO {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Request {
        private String nombre;
        private String perfil;
        private String descripcion;
        private String fotografiaUrl;
        private String cvUrl;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long id;
        private String nombre;
        private String perfil;
        private String descripcion;
        private String fotografiaUrl;
        private String cvUrl;
    }
}
