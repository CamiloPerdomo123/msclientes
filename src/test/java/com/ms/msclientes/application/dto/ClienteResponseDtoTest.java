package com.ms.msclientes.application.dto;

import com.ms.msclientes.application.dto.out.ClienteResponseDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ClienteResponseDtoTest {

    @Test
    void shouldCreateClienteResponseDtoCorrectly() {

        ClienteResponseDto dto = new ClienteResponseDto(
                "Juan Perez",
                "CL-001",
                true,
                "Cliente creado correctamente"
        );

        Assertions.assertEquals("Juan Perez", dto.nombre());
        Assertions.assertEquals("CL-001", dto.clienteId());
        Assertions.assertTrue(dto.estado());
        Assertions.assertEquals("Cliente creado correctamente", dto.mensaje());
    }
}
