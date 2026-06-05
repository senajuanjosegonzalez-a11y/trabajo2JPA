package com.Deklaan.Trabajo2.Dto;

import java.time.LocalDate;
import java.time.LocalTime;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class ReservaResponseDto {
    private Long id;
    private LocalDate fecha;
    private LocalTime hora;
    private String estado;
    private ClienteInfo cliente;
    private ServicioInfo servicio;

    @Data
    @AllArgsConstructor
    public static class ClienteInfo {
        private Long id;
        private String nombre;
    }

    @Data
    @AllArgsConstructor
    public static class ServicioInfo {
        private Long id;
        private String nombre;
    }
}