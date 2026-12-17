package com.syncpass.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 
public class EventoDTO {
    private String id;
    private String proyectoId;
    private String nombre;
    private String fechaHora;
    private Integer cupos;
    private String direccion;
    private Double gpsLatitud;
    private Double gpsLongitud;
    private Long actualizado;
    private Long tiempoServidor; 
}
