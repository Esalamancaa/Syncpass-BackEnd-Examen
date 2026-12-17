package com.syncpass.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.syncpass.model.Inscripcion;
import com.syncpass.repository.InscripcionRepository;

@Service
public class InscripcionService {
private final InscripcionRepository repository;

    public InscripcionService(InscripcionRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Inscripcion> obtenerDesde(Long since) {
        return repository.findByActualizadoGreaterThan(since);
    }

    @Transactional
    public List<String> sincronizar(List<Inscripcion> lote) {
        List<String> aceptados = new ArrayList<>();
        for (Inscripcion inscripcion : lote) {
            boolean masReciente = repository.findById(inscripcion.getId())
                    .map(actual -> inscripcion.getActualizado() >= actual.getActualizado())
                    .orElse(true);
            if (masReciente) {
                repository.save(inscripcion);
            }
            aceptados.add(inscripcion.getId());
        }
        return aceptados;
    }
}
