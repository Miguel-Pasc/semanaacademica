package com.gestor.conferencias.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "conferencias")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Conferencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoConferencia tipo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Escenario escenario;

    @Column(nullable = false)
    private Integer cupo;

    private Integer cupoDisponible;

    @Column(nullable = false)
    private LocalTime horaInicio;

    @Column(nullable = false)
    private LocalTime horaFin;

    private String logoUrl; // URL de Cloudinary

    @OneToMany(mappedBy = "conferencia", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Conferencista> conferencistas = new ArrayList<>();

    // Inicializa cupoDisponible al persistir por primera vez
    @PrePersist
    public void prePersist() {
        this.cupoDisponible = this.cupo;
    }

    public enum TipoConferencia {
        INAUGURACION, TALLER, CONFERENCIA
    }

    public enum Escenario {
        AULA_MAGNA, SALA_DE_COMPUTO, ZONA_DE_CULTIVOS
    }
}
