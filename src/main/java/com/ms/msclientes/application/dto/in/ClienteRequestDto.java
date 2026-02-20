package com.ms.msclientes.application.dto.in;

import jakarta.validation.constraints.*;

public record ClienteRequestDto(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre no puede superar los 100 caracteres")
        String nombre,

        @NotBlank(message = "El género es obligatorio")
        @Size(max = 20, message = "El género no puede superar los 20 caracteres")
        String genero,

        @NotNull(message = "La edad es obligatoria")
        @Min(value = 0, message = "La edad no puede ser negativa")
        @Max(value = 120, message = "Edad inválida")
        Integer edad,

        @NotBlank(message = "La identificación es obligatoria")
        @Size(max = 20, message = "La identificación no puede superar los 20 caracteres")
        @Pattern(regexp = "^[0-9]+$", message = "La identificación solo debe contener números")
        String identificacion,

        @Size(max = 200, message = "La dirección no puede superar los 200 caracteres")
        String direccion,

        @Size(max = 20, message = "El teléfono no puede superar los 20 caracteres")
        @Pattern(regexp = "^[0-9]+$", message = "El teléfono solo debe contener números")
        String telefono,

        @NotBlank(message = "La contraseña es obligatoria")
        @Size(min = 6, max = 30, message = "La contraseña debe tener entre 6 y 30 caracteres")
        String contrasena,

        Boolean estado,

        @NotBlank(message = "La cuenta es obligatoria")
        String tipoCuenta
) {}
