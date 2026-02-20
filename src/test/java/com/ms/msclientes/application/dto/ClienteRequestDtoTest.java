package com.ms.msclientes.application.dto;

import com.ms.msclientes.application.dto.in.ClienteRequestDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ClienteRequestDtoTest {

    @Test
    void shouldCreateClienteRequestDtoCorrectly() {

        ClienteRequestDto dto = new ClienteRequestDto(
                "Juan Perez",
                "Masculino",
                30,
                "12345678",
                "Calle 123",
                "3001234567",
                "password123",
                true,
                "ahorros"
        );

        Assertions.assertEquals("Juan Perez", dto.nombre());
        Assertions.assertEquals("Masculino", dto.genero());
        Assertions.assertEquals(30, dto.edad());
        Assertions.assertEquals("12345678", dto.identificacion());
        Assertions.assertEquals("Calle 123", dto.direccion());
        Assertions.assertEquals("3001234567", dto.telefono());
        Assertions.assertEquals("password123", dto.contrasena());
        Assertions.assertTrue(dto.estado());
    }
}