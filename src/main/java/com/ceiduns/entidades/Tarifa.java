package com.ceiduns.entidades;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
public class Tarifa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "La modalidad es obligatoria")
    @Size(max = 20, message = "Máximo 20 caracteres")
    private String modalidad;

    @NotBlank(message = "El tipo de estudiante es obligatorio")
    @Size(max = 50, message = "Máximo 50 caracteres")
    private String tipoEstudiante;

    @NotBlank(message = "La condición es obligatoria")
    @Size(max = 50, message = "Máximo 50 caracteres")
    private String condicion;

    @NotNull(message = "El monto es obligatorio")
    @DecimalMin(value = "0.0", message = "El monto no puede ser negativo")
    private Double monto;

    @NotBlank(message = "El código de pago es obligatorio")
    @Size(max = 20, message = "Máximo 20 caracteres")
    private String codigoPago;
}
