package com.syncpass.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Eventos")
@Data 
@NoArgsConstructor
@AllArgsConstructor
public class Evento {
    @Id 
    @JsonProperty("id")
    @Column(name = "id_evento", nullable = false)
    private String idEvento;

    @Column(name = "id_proyecto", nullable = false)
    private String proyectoId;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "fecha", nullable = false)
    private String fecha;

    @Column(name = "hora", nullable = false)
    private String hora;

    @Column(name = "cupos", nullable = false)
    private int cupos;

    @Column(name = "direccion", nullable = false)
    private String direccion;

    @Column(name = "gps_latitud", nullable = false)
    private double gpsLatitud;

    @Column(name = "gps_longitud", nullable = false)
    private double gpsLongitud;

    @JsonProperty("estado")
    @Column(name = "estado", nullable = false)
        private Boolean estadoProyecto;
    
    @Column(name = "actualizado", nullable = false)
        private Long actualizado;
}