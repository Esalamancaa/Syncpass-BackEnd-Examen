package com.syncpass.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 
public class ProyectoLoteResponse {
    private List<String> aceptados;
    private Long horaServidor;
}
