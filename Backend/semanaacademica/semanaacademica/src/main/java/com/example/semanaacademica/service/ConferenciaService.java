package com.gestor.conferencias.service;

import com.gestor.conferencias.dto.ConferenciaDTO;
import com.gestor.conferencias.dto.ConferencistaDTO;
import com.gestor.conferencias.model.Conferencia;
import com.gestor.conferencias.model.Conferencista;
import com.gestor.conferencias.repository.ConferenciaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ConferenciaService {

    private final ConferenciaRepository conferenciaRepository;

    // ─── CREAR ──────────────────────────────────────────────────────────────

    @Transactional
    public ConferenciaDTO.Response crear(ConferenciaDTO.Request request) {
        Conferencia conferencia = Conferencia.builder()
                .nombre(request.getNombre())
                .descripcion(request.getDescripcion())
                .tipo(request.getTipo())
                .escenario(request.getEscenario())
                .cupo(request.getCupo())
                .horaInicio(request.getHoraInicio())
                .horaFin(request.getHoraFin())
                .logoUrl(request.getLogoUrl())
                .build();

        // Agregar conferencistas si vienen en el request
        if (request.getConferencistas() != null) {
            List<Conferencista> conferencistas = request.getConferencistas().stream()
                    .map(c -> Conferencista.builder()
                            .nombre(c.getNombre())
                            .perfil(c.getPerfil())
                            .descripcion(c.getDescripcion())
                            .fotografiaUrl(c.getFotografiaUrl())
                            .cvUrl(c.getCvUrl())
                            .conferencia(conferencia)
                            .build())
                    .collect(Collectors.toList());
            conferencia.setConferencistas(conferencistas);
        }

        return toResponse(conferenciaRepository.save(conferencia));
    }

    // ─── OBTENER TODAS ───────────────────────────────────────────────────────

    @Transactional(readOnly = true)
    public List<ConferenciaDTO.Response> obtenerTodas() {
        return conferenciaRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ─── OBTENER POR ID ──────────────────────────────────────────────────────

    @Transactional(readOnly = true)
    public ConferenciaDTO.Response obtenerPorId(Long id) {
        return toResponse(buscarPorId(id));
    }

    // ─── ACTUALIZAR ──────────────────────────────────────────────────────────

    @Transactional
    public ConferenciaDTO.Response actualizar(Long id, ConferenciaDTO.Request request) {
        Conferencia conferencia = buscarPorId(id);

        conferencia.setNombre(request.getNombre());
        conferencia.setDescripcion(request.getDescripcion());
        conferencia.setTipo(request.getTipo());
        conferencia.setEscenario(request.getEscenario());
        conferencia.setHoraInicio(request.getHoraInicio());
        conferencia.setHoraFin(request.getHoraFin());
        conferencia.setLogoUrl(request.getLogoUrl());

        // Recalcular cupo disponible si el cupo total cambió
        int diferencia = request.getCupo() - conferencia.getCupo();
        conferencia.setCupo(request.getCupo());
        conferencia.setCupoDisponible(conferencia.getCupoDisponible() + diferencia);

        // Reemplazar conferencistas
        if (request.getConferencistas() != null) {
            conferencia.getConferencistas().clear();
            List<Conferencista> nuevos = request.getConferencistas().stream()
                    .map(c -> Conferencista.builder()
                            .nombre(c.getNombre())
                            .perfil(c.getPerfil())
                            .descripcion(c.getDescripcion())
                            .fotografiaUrl(c.getFotografiaUrl())
                            .cvUrl(c.getCvUrl())
                            .conferencia(conferencia)
                            .build())
                    .collect(Collectors.toList());
            conferencia.getConferencistas().addAll(nuevos);
        }

        return toResponse(conferenciaRepository.save(conferencia));
    }

    // ─── ELIMINAR ────────────────────────────────────────────────────────────

    @Transactional
    public void eliminar(Long id) {
        if (!conferenciaRepository.existsById(id)) {
            throw new EntityNotFoundException("Conferencia no encontrada con id: " + id);
        }
        conferenciaRepository.deleteById(id);
    }

    // ─── MAPPER INTERNO ──────────────────────────────────────────────────────

    private Conferencia buscarPorId(Long id) {
        return conferenciaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Conferencia no encontrada con id: " + id));
    }

    private ConferenciaDTO.Response toResponse(Conferencia c) {
        List<ConferencistaDTO.Response> conferencistas = c.getConferencistas().stream()
                .map(conf -> ConferencistaDTO.Response.builder()
                        .id(conf.getId())
                        .nombre(conf.getNombre())
                        .perfil(conf.getPerfil())
                        .descripcion(conf.getDescripcion())
                        .fotografiaUrl(conf.getFotografiaUrl())
                        .cvUrl(conf.getCvUrl())
                        .build())
                .collect(Collectors.toList());

        return ConferenciaDTO.Response.builder()
                .id(c.getId())
                .nombre(c.getNombre())
                .descripcion(c.getDescripcion())
                .tipo(c.getTipo())
                .escenario(c.getEscenario())
                .cupo(c.getCupo())
                .cupoDisponible(c.getCupoDisponible())
                .horaInicio(c.getHoraInicio())
                .horaFin(c.getHoraFin())
                .logoUrl(c.getLogoUrl())
                .conferencistas(conferencistas)
                .build();
    }
}
