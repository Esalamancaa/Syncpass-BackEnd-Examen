package com.syncpass.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InscripcionDTO {
    private String id;
    private String usuarioId;
    private String eventoId;
    private Boolean asistio; 
    private Long fechaInscripcion;
    private Long actualizado; 
}
