package com.syncpass.controller;


import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.syncpass.model.Evento;
import com.syncpass.service.EventoService;

@RestController 
@RequestMapping("/api/eventos")
public class EventoController {

    private final EventoService service;

    public EventoController(EventoService service){
        this.service = service;
    }

    @GetMapping
    public List<Evento> bajar(@RequestParam(defaultValue = "0") Long since){
        return service.obtenerDesde(since);
    }

    @PostMapping
    public Map<String, List<String>> subir(@RequestBody List<Evento> lote){
        return Map.of("aceptados", service.sincronizar(lote));
    }

}