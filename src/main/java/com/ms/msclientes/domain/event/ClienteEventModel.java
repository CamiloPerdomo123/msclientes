package com.ms.msclientes.domain.event;

public record ClienteEventModel(
        String clienteId,
        String nombre,
        String identificacion,
        Boolean estado,
        String tipoCuenta
) {
}
