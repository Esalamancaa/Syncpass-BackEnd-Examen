package com.syncpass.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.syncpass.model.Inscripcion;

public interface InscripcionRepository extends JpaRepository<Inscripcion, String> {
    List<Inscripcion> findByActualizadoGreaterThan(Long since);
}
