package com.ms.msclientes.application.impl;

import com.ms.msclientes.application.ApplicationException;
import com.ms.msclientes.application.dto.in.ClienteRequestDto;
import com.ms.msclientes.application.dto.out.ClienteResponseDto;
import com.ms.msclientes.application.mapper.ClienteApplicationMapper;
import com.ms.msclientes.application.port.output.IClienteRepositoryAdapter;
import com.ms.msclientes.domain.model.ClienteModel;
import com.ms.msclientes.infrastructure.persistence.entity.ClienteEntity;
import com.ms.msclientes.infrastructure.persistence.mapper.ClientePersistenceMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    private IClienteRepositoryAdapter clienteRepository;

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @Mock
    private ClienteApplicationMapper clienteApplicationMapper;

    @Mock
    private ClientePersistenceMapper clientePersistenceMapper;

    @InjectMocks
    private ClienteService clienteService;

    private ClienteRequestDto requestDto;
    private ClienteModel model;
    private ClienteEntity entity;
    private ClienteResponseDto responseDto;

    @BeforeEach
    void setup() {
        requestDto = new ClienteRequestDto(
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

        model = mock(ClienteModel.class);
        entity = new ClienteEntity();
        responseDto = new ClienteResponseDto("Juan", "1", true, "OK");
    }

    @Test
    void deberiaCrearClienteExitosamente() {

        when(clienteRepository.existsByIdentificacion("123")).thenReturn(false);

        when(clienteApplicationMapper.toModel(requestDto)).thenReturn(model);
        when(clientePersistenceMapper.toEntity(model)).thenReturn(entity);
        when(clienteRepository.save(entity)).thenReturn(entity);
        when(clientePersistenceMapper.toModel(entity)).thenReturn(model);

        when(model.clienteId()).thenReturn("1");
        when(model.nombre()).thenReturn("Juan");
        when(model.estado()).thenReturn(true);

        when(clienteApplicationMapper.toResponse(any(), any()))
                .thenReturn(responseDto);

        ClienteResponseDto result = clienteService.create(requestDto);

        assertNotNull(result);

        verify(eventPublisher).publishEvent(Mockito.any(Object.class));
    }

    @Test
    void deberiaLanzarExcepcionCuandoClienteYaExiste() {
        when(clienteRepository.existsByIdentificacion("123")).thenReturn(true);

        assertThrows(ApplicationException.class,
                () -> clienteService.create(requestDto));

        verify(clienteRepository, never()).save(any());
    }


    @Test
    void deberiaRetornarClienteCuandoExiste() {

        when(clienteRepository.findByIdentificacion("123"))
                .thenReturn(Optional.of(entity));

        when(clienteApplicationMapper.mapToResponse(any(), any()))
                .thenReturn(responseDto);

        ClienteResponseDto result = clienteService.getByIdentificacion("123");

        assertNotNull(result);
    }

    @Test
    void deberiaLanzarExcepcionCuandoClienteNoExiste() {

        when(clienteRepository.findByIdentificacion("123"))
                .thenReturn(Optional.empty());

        assertThrows(ApplicationException.class,
                () -> clienteService.getByIdentificacion("123"));
    }


    @Test
    void deberiaRetornarListaDeClientes() {

        when(clienteRepository.findAll())
                .thenReturn(List.of(entity));

        when(clienteApplicationMapper.mapToResponse(any(), any()))
                .thenReturn(responseDto);

        List<ClienteResponseDto> result = clienteService.getAll();

        assertEquals(1, result.size());
    }


    @Test
    void deberiaActualizarClienteExitosamente() {

        when(clienteRepository.findByIdentificacion("123"))
                .thenReturn(Optional.of(entity));

        when(clienteRepository.save(entity))
                .thenReturn(entity);

        when(clienteApplicationMapper.mapToResponse(any(), any()))
                .thenReturn(responseDto);

        ClienteResponseDto result =
                clienteService.update("123", requestDto);

        assertNotNull(result);
        verify(clienteRepository).save(entity);
    }

    @Test
    void deberiaLanzarExcepcionCuandoSeIntentaActualizarClienteInexistente() {

        when(clienteRepository.findByIdentificacion("123"))
                .thenReturn(Optional.empty());

        assertThrows(ApplicationException.class,
                () -> clienteService.update("123", requestDto));
    }

    @Test
    void deberiaEliminarClienteExitosamente() {

        when(clienteRepository.findByIdentificacion("123"))
                .thenReturn(Optional.of(entity));

        clienteService.delete("123");

        verify(clienteRepository).delete(entity);
    }

    @Test
    void deberiaLanzarExcepcionCuandoSeIntentaEliminarClienteInexistente() {

        when(clienteRepository.findByIdentificacion("123"))
                .thenReturn(Optional.empty());

        assertThrows(ApplicationException.class,
                () -> clienteService.delete("123"));
    }
}
