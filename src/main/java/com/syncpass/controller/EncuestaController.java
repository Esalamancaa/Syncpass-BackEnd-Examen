package com.syncpass.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.syncpass.service.EncuestaService;

@RestController 
@RequestMapping("/api/encuestas")
public class EncuestaController {

    @Autowired 
    private final EncuestaService service;

    public EncuestaController(EncuestaService service){
        this.service = service;
    }
}
