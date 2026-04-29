package com.gestor.conferencias.repository;

import com.gestor.conferencias.model.Conferencia;
import com.gestor.conferencias.model.Conferencia.TipoConferencia;
import com.gestor.conferencias.model.Conferencia.Escenario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConferenciaRepository extends JpaRepository<Conferencia, Long> {

    // Filtrar por tipo
    List<Conferencia> findByTipo(TipoConferencia tipo);

    // Filtrar por escenario
    List<Conferencia> findByEscenario(Escenario escenario);

    // Buscar por nombre (contiene, sin importar mayúsculas)
    List<Conferencia> findByNombreContainingIgnoreCase(String nombre);

    // Solo conferencias con cupo disponible
    List<Conferencia> findByCupoDisponibleGreaterThan(int minimo);
}
