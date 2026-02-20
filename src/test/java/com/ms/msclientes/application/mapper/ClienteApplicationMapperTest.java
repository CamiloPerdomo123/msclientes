package com.ms.msclientes.application.mapper;

import com.ms.msclientes.application.dto.in.ClienteRequestDto;
import com.ms.msclientes.application.dto.out.ClienteResponseDto;
import com.ms.msclientes.domain.model.ClienteModel;
import com.ms.msclientes.infrastructure.persistence.entity.ClienteEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClienteApplicationMapperTest {

    private ClienteApplicationMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new ClienteApplicationMapper();
    }

    @Test
    void deberiaConvertirRequestDtoAModelo() {

        ClienteRequestDto dto = new ClienteRequestDto(
                "Juan",
                "M",
                30,
                "123",
                "Calle",
                "300",
                "pass123",
                true,
                "ahorros"
        );

        ClienteModel model = mapper.toModel(dto);

        assertAll(
                () -> assertEquals("Juan", model.nombre()),
                () -> assertEquals("M", model.genero()),
                () -> assertEquals(30, model.edad()),
                () -> assertEquals("123", model.identificacion()),
                () -> assertEquals("Calle", model.direccion()),
                () -> assertEquals("300", model.telefono()),
                () -> assertEquals("pass123", model.contrasena())
        );
    }

    @Test
    void deberiaConvertirModeloAResponseDto() {

        ClienteModel model = ClienteModel.crear(
                "Juan",
                "M",
                30,
                "123",
                "Calle",
                "300",
                "pass123"
        );

        String mensaje = "Cliente creado correctamente";

        ClienteResponseDto response = mapper.toResponse(model, mensaje);

        assertAll(
                () -> assertEquals(model.nombre(), response.nombre()),
                () -> assertEquals(model.clienteId(), response.clienteId()),
                () -> assertEquals(model.estado(), response.estado()),
                () -> assertEquals(mensaje, response.mensaje())
        );
    }


    @Test
    void deberiaConvertirEntidadAResponseDto() {

        ClienteEntity entity = new ClienteEntity();
        entity.setNombre("Juan");
        entity.setClienteId("1");
        entity.setEstado(true);

        String mensaje = "Cliente encontrado";

        ClienteResponseDto response = mapper.mapToResponse(entity, mensaje);

        assertAll(
                () -> assertEquals("Juan", response.nombre()),
                () -> assertEquals("1", response.clienteId()),
                () -> assertTrue(response.estado()),
                () -> assertEquals(mensaje, response.mensaje())
        );
    }
}
