package com.gestor.conferencias.dto;

import com.gestor.conferencias.model.Conferencia.TipoConferencia;
import com.gestor.conferencias.model.Conferencia.Escenario;
import lombok.*;

import java.time.LocalTime;
import java.util.List;

// ─── REQUEST ────────────────────────────────────────────────────────────────

public class ConferenciaDTO {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Request {
        private String nombre;
        private String descripcion;
        private TipoConferencia tipo;
        private Escenario escenario;
        private Integer cupo;
        private LocalTime horaInicio;
        private LocalTime horaFin;
        private String logoUrl;
        private List<ConferencistaDTO.Request> conferencistas;
    }

    // ─── RESPONSE ───────────────────────────────────────────────────────────

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long id;
        private String nombre;
        private String descripcion;
        private TipoConferencia tipo;
        private Escenario escenario;
        private Integer cupo;
        private Integer cupoDisponible;
        private LocalTime horaInicio;
        private LocalTime horaFin;
        private String logoUrl;
        private List<ConferencistaDTO.Response> conferencistas;
    }
}
