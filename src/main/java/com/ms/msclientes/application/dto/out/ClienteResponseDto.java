package com.ms.msclientes.application.dto.out;

public record  ClienteResponseDto(

        String nombre,
        String clienteId,
        Boolean estado,
        String mensaje
)
{ }
