package com.syncpass.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.syncpass.model.Usuario;
import com.syncpass.service.UsuarioService;

@RestController 
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service){
        this.service = service;
    }

    @GetMapping
    public List<Usuario> bajar(@RequestParam(defaultValue = "0") Long since) {
        return service.obtenerDesde(since);
    }

    @PostMapping("/batch")
    public Map<String, Object> subir(@RequestBody List<Usuario> lote) {
        Map<String, Object> resp = new HashMap<>();
        resp.put("aceptados", service.sincronizar(lote));
        resp.put("horaServidor", System.currentTimeMillis());
        return resp;
    }
}
