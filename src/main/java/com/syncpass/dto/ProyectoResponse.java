package com.syncpass.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 
public class ProyectoResponse {
    private String id;
    private String titulo;
    private String descripcion;
    private String areaTematica;
    private String unidadVecinal;
    private String encargado;
    private String fechaInicio;
    private String fechaTermino;
    private Boolean estado;
    private Long actualizado;
    private Long tiempoServidor;
}
