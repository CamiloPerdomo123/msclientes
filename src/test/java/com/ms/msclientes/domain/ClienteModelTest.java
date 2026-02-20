package com.ms.msclientes.domain;

import com.ms.msclientes.domain.model.ClienteModel;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClienteModelTest {

    @Test
    void deberiaCrearClienteCuandoDatosSonValidos() {

        ClienteModel cliente = ClienteModel.crear(
                "Juan",
                "M",
                25,
                "123",
                "Calle 123",
                "300123",
                "password123"
        );

        assertAll(
                () -> assertEquals("Juan", cliente.nombre()),
                () -> assertEquals("M", cliente.genero()),
                () -> assertEquals(25, cliente.edad()),
                () -> assertEquals("123", cliente.identificacion()),
                () -> assertEquals("Calle 123", cliente.direccion()),
                () -> assertEquals("300123", cliente.telefono()),
                () -> assertNotNull(cliente.clienteId()),
                () -> assertFalse(cliente.clienteId().isBlank()),
                () -> assertEquals("password123", cliente.contrasena()),
                () -> assertTrue(cliente.estado())
        );
    }

    @Test
    void deberiaLanzarExcepcionCuandoNombreEsNulo() {

        assertThrows(DomainException.class, () ->
                ClienteModel.crear(
                        null,
                        "M",
                        25,
                        "123",
                        "Calle",
                        "300",
                        "password123"
                )
        );
    }

    @Test
    void deberiaLanzarExcepcionCuandoNombreEsVacio() {

        assertThrows(DomainException.class, () ->
                ClienteModel.crear(
                        "",
                        "M",
                        25,
                        "123",
                        "Calle",
                        "300",
                        "password123"
                )
        );
    }

    @Test
    void deberiaLanzarExcepcionCuandoEdadEsMenorA18() {

        assertThrows(DomainException.class, () ->
                ClienteModel.crear(
                        "Juan",
                        "M",
                        17,
                        "123",
                        "Calle",
                        "300",
                        "password123"
                )
        );
    }

    @Test
    void deberiaLanzarExcepcionCuandoIdentificacionEsNula() {

        assertThrows(DomainException.class, () ->
                ClienteModel.crear(
                        "Juan",
                        "M",
                        25,
                        null,
                        "Calle",
                        "300",
                        "password123"
                )
        );
    }

    @Test
    void deberiaLanzarExcepcionCuandoIdentificacionEsVacia() {

        assertThrows(DomainException.class, () ->
                ClienteModel.crear(
                        "Juan",
                        "M",
                        25,
                        "",
                        "Calle",
                        "300",
                        "password123"
                )
        );
    }

    @Test
    void deberiaLanzarExcepcionCuandoContrasenaEsMuyCorta() {

        assertThrows(DomainException.class, () ->
                ClienteModel.crear(
                        "Juan",
                        "M",
                        25,
                        "123",
                        "Calle",
                        "300",
                        "123"
                )
        );
    }
}
