package com.ceiduns.entidades;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Certificado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "matricula_id", nullable = false)
    private Matricula matricula;

    @Column(name = "codigo_certificado", unique = true, nullable = false, length = 50)
    private String codigoCertificado;

    @Column(name = "firma_digital", nullable = false, length = 500)
    private String firmaDigital;

    @Column(name = "fecha_generacion", nullable = false)
    private LocalDateTime fechaGeneracion;

    @Column(name = "promedio_final", nullable = false)
    private Double promedioFinal;

    @Column(name = "estado", length = 20)
    private String estado = "Válido"; // Válido, Revocado

    @Column(name = "datos_certificado", columnDefinition = "TEXT")
    private String datosCertificado; // JSON con toda la información
}