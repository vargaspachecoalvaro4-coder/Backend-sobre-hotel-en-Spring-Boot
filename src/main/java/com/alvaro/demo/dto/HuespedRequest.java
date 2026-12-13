package com.alvaro.demo.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalTime;

/**
 * Datos que React envía al crear o editar un huésped.
 * No incluye "id": lo genera la base de datos.
 * Los mensajes son los mismos que ya usa el formulario de React.
 */
public record HuespedRequest(

        @NotBlank(message = "Ingresa los nombres")
        @Size(max = 100, message = "Máximo 100 caracteres")
        String nombres,

        @NotBlank(message = "Ingresa los apellidos")
        @Size(max = 100, message = "Máximo 100 caracteres")
        String apellidos,

        @NotNull(message = "Ingresa el DNI")
        @Pattern(regexp = "\\d{8}", message = "El DNI debe tener 8 dígitos")
        String dni,

        @NotNull(message = "Ingresa un precio válido")
        @Positive(message = "Ingresa un precio válido")
        @Digits(integer = 8, fraction = 2, message = "El precio admite hasta 2 decimales")
        BigDecimal precio,

        @NotNull(message = "Ingresa la hora de ingreso")
        @JsonFormat(pattern = "HH:mm")
        LocalTime horaIngreso,

        @NotNull(message = "Ingresa la hora de salida")
        @JsonFormat(pattern = "HH:mm")
        LocalTime horaSalida
) {
}
