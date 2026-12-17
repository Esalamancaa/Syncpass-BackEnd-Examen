package com.syncpass.mapper;

import org.springframework.stereotype.Component;

import com.syncpass.dto.ProyectoLoteResponse;
import com.syncpass.dto.ProyectoRequest;
import com.syncpass.dto.ProyectoResponse;
import com.syncpass.model.Proyecto;

@Component 
public class ProyectoMapper {
    public ProyectoResponse toResponse(Proyecto p) {
        ProyectoResponse r = new ProyectoResponse();
        r.setId(p.getIdProyecto());
        r.setTitulo(p.getTituloProyecto());
        r.setDescripcion(p.getDescripcionProyecto());
        r.setAreaTematica(p.getAreaTematica());
        r.setUnidadVecinal(p.getUnidadVecinal());
        r.setEncargado(p.getEncargadoProyecto());
        r.setFechaInicio(p.getFechaInicioProyecto());
        r.setFechaTermino(p.getFechaTerminoProyecto());
        r.setEstado(p.getEstadoProyecto());
        r.setActualizado(p.getActualizado());
        return r;
    }

    public Proyecto toEntity(ProyectoRequest req) {
        Proyecto p = new Proyecto();
        p.setIdProyecto(req.getId());
        p.setTituloProyecto(req.getTitulo());
        p.setDescripcionProyecto(req.getDescripcion());
        p.setAreaTematica(req.getAreaTematica());
        p.setUnidadVecinal(req.getUnidadVecinal());
        p.setEncargadoProyecto(req.getEncargado());
        p.setFechaInicioProyecto(req.getFechaInicio());
        p.setFechaTerminoProyecto(req.getFechaTermino());
        p.setEstadoProyecto(req.getEstado());
        p.setActualizado(req.getActualizado());
        return p;
    }
}