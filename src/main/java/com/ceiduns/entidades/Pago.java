// Pago.java
package com.ceiduns.entidades;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "alumno_id", nullable = false)
    private Alumno alumno;

    @ManyToOne
    @JoinColumn(name = "tarifa_id", nullable = false)
    private Tarifa tarifa;

    @NotBlank(message = "El estado es obligatorio")
    @Size(max = 20, message = "Máximo 20 caracteres")
    private String estado;

    @NotNull(message = "La fecha de pago es obligatoria")
    private LocalDate fechaPago;
}
