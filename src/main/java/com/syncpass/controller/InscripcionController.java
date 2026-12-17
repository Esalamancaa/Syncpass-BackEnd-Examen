package com.syncpass.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.syncpass.model.Inscripcion;
import com.syncpass.service.InscripcionService;

@RestController
@RequestMapping("/api/inscripciones")
public class InscripcionController {

    private final InscripcionService service;

    public InscripcionController(InscripcionService service){
        this.service = service;
    }

    @GetMapping
    public List<Inscripcion> bajar(@RequestParam(defaultValue = "0") Long since) {
        return service.obtenerDesde(since);
    }

    @PostMapping("/batch")
    public Map<String, List<String>> subir(@RequestBody List<Inscripcion> lote) {
        return Map.of("aceptados", service.sincronizar(lote));
    }
}
