package com.syncpass.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.syncpass.dto.ProyectoLoteResponse;
import com.syncpass.dto.ProyectoRequest;
import com.syncpass.dto.ProyectoResponse;
import com.syncpass.mapper.ProyectoMapper;
import com.syncpass.repository.ProyectoRepository;

@Service 
public class ProyectoService {

    private final ProyectoRepository repository;
    private final ProyectoMapper mapper;

    public ProyectoService(ProyectoRepository repository, ProyectoMapper mapper){
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<ProyectoResponse> listarDesde(long since){
        long ahora = System.currentTimeMillis();
        return repository.findByActualizadoGreaterThan(since).stream()
                .map(mapper::toResponse)
                .peek(dto-> dto.setTiempoServidor(ahora))
                .toList();
    }

    public ProyectoLoteResponse guardarLote(List<ProyectoRequest> lote){
        List<String> aceptados = new ArrayList<>();
        for (ProyectoRequest req : lote) {
            repository.save(mapper.toEntity(req));
            aceptados.add(req.getId());
        }
        return new ProyectoLoteResponse(aceptados, System.currentTimeMillis());
    }
}
