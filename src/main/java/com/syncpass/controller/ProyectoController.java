package com.syncpass.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.syncpass.dto.ProyectoLoteResponse;
import com.syncpass.dto.ProyectoRequest;
import com.syncpass.dto.ProyectoResponse;
import com.syncpass.service.ProyectoService;

@RestController 
@RequestMapping("/api/proyectos")
public class ProyectoController {

    @Autowired 
    private final ProyectoService service;

    public ProyectoController(ProyectoService service){
        this.service = service;
    }

    @GetMapping
    public List<ProyectoResponse> bajar(@RequestParam(defaultValue = "0") long since) {
        return service.listarDesde(since);
    }

    @PostMapping
    public ProyectoLoteResponse subir(@RequestBody List<ProyectoRequest> lote) {
        return service.guardarLote(lote);
    }

}
