package com.ms.msclientes.infrastructure.persistence;

import com.ms.msclientes.infrastructure.persistence.entity.ClienteEntity;
import com.ms.msclientes.infrastructure.persistence.repository.ClienteJpaRepository;
import com.ms.msclientes.infrastructure.persistence.repository.ClienteRepositoryAdapterAdapter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClienteRepositoryAdapterTest {

    @Mock
    private ClienteJpaRepository clienteJpaRepository;

    @InjectMocks
    private ClienteRepositoryAdapterAdapter adapter;

    private ClienteEntity entity;

    @BeforeEach
    void setup() {
        entity = new ClienteEntity();
        entity.setClienteId("1");
        entity.setNombre("Juan");
    }

    @Test
    void deberiaGuardarCliente() {

        when(clienteJpaRepository.save(entity)).thenReturn(entity);

        ClienteEntity result = adapter.save(entity);

        assertNotNull(result);
        assertEquals("1", result.getClienteId());

        verify(clienteJpaRepository).save(entity);
    }

    @Test
    void deberiaBuscarPorIdentificacion() {

        when(clienteJpaRepository.findByIdentificacion("123"))
                .thenReturn(Optional.of(entity));

        Optional<ClienteEntity> result =
                adapter.findByIdentificacion("123");

        assertTrue(result.isPresent());
        assertEquals("Juan", result.get().getNombre());

        verify(clienteJpaRepository).findByIdentificacion("123");
    }

    @Test
    void deberiaRetornarTodosLosClientes() {

        when(clienteJpaRepository.findAll())
                .thenReturn(List.of(entity));

        List<ClienteEntity> result = adapter.findAll();

        assertEquals(1, result.size());
        verify(clienteJpaRepository).findAll();
    }

    @Test
    void deberiaEliminarCliente() {

        doNothing().when(clienteJpaRepository).delete(entity);

        adapter.delete(entity);

        verify(clienteJpaRepository).delete(entity);
    }

    @Test
    void deberiaValidarSiExistePorIdentificacion() {

        when(clienteJpaRepository.existsByIdentificacion("123"))
                .thenReturn(true);

        boolean exists =
                adapter.existsByIdentificacion("123");

        assertTrue(exists);

        verify(clienteJpaRepository).existsByIdentificacion("123");
    }
}