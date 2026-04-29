package com.gestor.conferencias.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "conferencistas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Conferencista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    private String perfil;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    private String fotografiaUrl;  // URL de Cloudinary
    private String cvUrl;          // URL de Cloudinary

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "conferencia_id", nullable = false)
    private Conferencia conferencia;
}
