package com.syncpass.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.syncpass.model.Inscripcion;
import com.syncpass.repository.EventoRepository;
import com.syncpass.repository.InscripcionRepository;

@Service
public class InscripcionService {
private final InscripcionRepository repository;
private final EventoRepository repositorio;

    public InscripcionService(InscripcionRepository repository, EventoRepository repositorio) {
        this.repository = repository;
        this.repositorio = repositorio;
    }

    @Transactional(readOnly = true)
    public List<Inscripcion> obtenerDesde(Long since) {
        return repository.findByActualizadoGreaterThan(since);
    }

    @Transactional
    public List<String> sincronizar(List<Inscripcion> lote) {
        List<String> aceptados = new ArrayList<>();
        for (Inscripcion inscripcion : lote) {
            Inscripcion actual = repository.findById(inscripcion.getId()).orElse(null);

            if (actual == null) {

                if (repositorio.descontarCupo(
                        inscripcion.getEventoId(), System.currentTimeMillis()) == 0) {
                    continue;
                }
                repository.save(inscripcion);
            } else if (inscripcion.getActualizado() >= actual.getActualizado()) {
                repository.save(inscripcion);
            }
            aceptados.add(inscripcion.getId());
        }
        return aceptados;
    }
}
