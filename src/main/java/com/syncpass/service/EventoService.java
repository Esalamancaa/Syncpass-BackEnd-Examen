package com.syncpass.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.syncpass.model.Evento;
import com.syncpass.repository.EventoRepository;

@Service 
public class EventoService {

    private final EventoRepository repositorio;

    public EventoService(EventoRepository repositorio){
        this.repositorio = repositorio;
    }
    
    @Transactional(readOnly = true)
    public List<Evento> obtenerDesde(Long since) {
        return repositorio.findByActualizadoGreaterThan(since);
    }

    @Transactional
    public List<String> sincronizar(List<Evento> lote) {
        List<String> aceptados = new ArrayList<>();
        for (Evento evento : lote) {
            boolean masReciente = repositorio.findById(evento.getIdEvento())
                    .map(actual -> evento.getActualizado() >= actual.getActualizado())
                    .orElse(true);
            if (masReciente) {
                repositorio.save(evento);
            }
            aceptados.add(evento.getIdEvento());
        }
        return aceptados;
}
}