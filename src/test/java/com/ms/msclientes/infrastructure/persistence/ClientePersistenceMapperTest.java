package com.ms.msclientes.infrastructure.persistence;

import com.ms.msclientes.domain.model.ClienteModel;
import com.ms.msclientes.infrastructure.persistence.entity.ClienteEntity;
import com.ms.msclientes.infrastructure.persistence.mapper.ClientePersistenceMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClientePersistenceMapperTest {

    private ClientePersistenceMapper mapper;

    @BeforeEach
    void setup() {
        mapper = new ClientePersistenceMapper();
    }

    @Test
    void deberiaConvertirModeloAEntidad() {

        ClienteModel model = new ClienteModel(
                "Juan",
                "M",
                30,
                "123",
                "Calle 123",
                "300123",
                "1",
                "password123",
                true
        );

        ClienteEntity entity = mapper.toEntity(model);

        assertAll(
                () -> assertEquals("1", entity.getClienteId()),
                () -> assertEquals("Juan", entity.getNombre()),
                () -> assertEquals("M", entity.getGenero()),
                () -> assertEquals(30, entity.getEdad()),
                () -> assertEquals("123", entity.getIdentificacion()),
                () -> assertEquals("Calle 123", entity.getDireccion()),
                () -> assertEquals("300123", entity.getTelefono()),
                () -> assertEquals("password123", entity.getContrasena()),
                () -> assertTrue(entity.getEstado())
        );
    }

    @Test
    void deberiaConvertirEntidadAModelo() {

        ClienteEntity entity = ClienteEntity.builder()
                .clienteId("1")
                .nombre("Juan")
                .genero("M")
                .edad(30)
                .identificacion("123")
                .direccion("Calle 123")
                .telefono("300123")
                .contrasena("password123")
                .estado(true)
                .build();

        ClienteModel model = mapper.toModel(entity);

        assertAll(
                () -> assertEquals("Juan", model.nombre()),
                () -> assertEquals("M", model.genero()),
                () -> assertEquals(30, model.edad()),
                () -> assertEquals("123", model.identificacion()),
                () -> assertEquals("Calle 123", model.direccion()),
                () -> assertEquals("300123", model.telefono()),
                () -> assertEquals("1", model.clienteId()),
                () -> assertEquals("password123", model.contrasena()),
                () -> assertTrue(model.estado())
        );
    }
}
