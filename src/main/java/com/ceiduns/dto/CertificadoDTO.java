package com.ceiduns.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CertificadoDTO {
    private Long alumnoId;
    private String nombreCompleto;
    private String email;
    private Long cicloId;
    private String nombreCiclo;
    private String idioma;
    private String nivel;
    private String modalidad;
    private Double promedioFinal;
    private LocalDateTime fechaCompletacion;
    private List<NotaCertificadoDTO> notas;
    
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class NotaCertificadoDTO {
        private String tipoNota;
        private Double valor;
        private Double peso;
    }
}