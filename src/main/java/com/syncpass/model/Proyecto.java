package com.syncpass.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity 
@Table(name = "Proyectos")
@Data 
@NoArgsConstructor 
@AllArgsConstructor 
public class Proyecto {
    @Id 
    @Column(name = "id_proyecto", nullable = false)
        private String idProyecto;

    @Column(name = "titulo", nullable = false)
        private String tituloProyecto;
    
    @Column(name = "descripcion", nullable = false)
        private String descripcionProyecto;

    @Column(name = "area_tematica", nullable = false)
        private String areaTematica;

    @Column(name = "unidad_vecinal", nullable = false)
        private String unidadVecinal;
    
    @Column(name = "encargado", nullable = false)
        private String encargadoProyecto;
    
    @Column(name = "fecha_inicio", nullable = false)
        private String fechaInicioProyecto;
    
    @Column(name = "fecha_termino", nullable = false)
        private String fechaTerminoProyecto;

    @Column(name = "estado", nullable = false)
        private Boolean estadoProyecto;
    
    @Column(name = "actualizado", nullable = false)
        private Long actualizado;
}
