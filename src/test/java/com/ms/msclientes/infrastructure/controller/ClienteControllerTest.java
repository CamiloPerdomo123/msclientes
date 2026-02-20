package com.ms.msclientes.infrastructure.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ms.msclientes.application.dto.in.ClienteRequestDto;
import com.ms.msclientes.application.dto.out.ClienteResponseDto;
import com.ms.msclientes.application.port.interactor.IClienteService;
import com.ms.msclientes.application.port.interactor.ILogging;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ClienteControllerTest {

    @Mock
    private IClienteService clienteService;

    @Mock
    private ILogging logging;

    @InjectMocks
    private ClienteController clienteController;

    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(clienteController)
                .build();
    }

    @Test
    void deberiaCrearClienteExitosamente() throws Exception {

        ClienteRequestDto request = new ClienteRequestDto(
                "Juan",
                "M",
                25,
                "123",
                "Calle",
                "300",
                "password123",
                true,
                "ahorros"
        );

        ClienteResponseDto response =
                new ClienteResponseDto("Juan", "1", true, "OK");

        when(clienteService.create(any())).thenReturn(response);

        mockMvc.perform(post("/api/v1/clientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nombre").value("Juan"))
                .andExpect(jsonPath("$.clienteId").value("1"));

        verify(clienteService).create(any());
    }


    @Test
    void deberiaRetornarClientePorIdentificacion() throws Exception {

        ClienteResponseDto response =
                new ClienteResponseDto("Juan", "1", true, "OK");

        when(clienteService.getByIdentificacion("123"))
                .thenReturn(response);

        mockMvc.perform(get("/api/v1/clientes/123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Juan"));

        verify(clienteService).getByIdentificacion("123");
    }

    @Test
    void deberiaRetornarListaDeClientes() throws Exception {

        ClienteResponseDto response =
                new ClienteResponseDto("Juan", "1", true, "OK");

        when(clienteService.getAll())
                .thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/clientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Juan"));

        verify(clienteService).getAll();
    }

    @Test
    void deberiaActualizarClienteExitosamente() throws Exception {

        ClienteRequestDto request = new ClienteRequestDto(
                "Juan",
                "M",
                25,
                "123",
                "Calle",
                "300",
                "password123",
                true,
                "ahorros"
        );

        ClienteResponseDto response =
                new ClienteResponseDto("Juan", "1", true, "Actualizado");

        when(clienteService.update(eq("123"), any()))
                .thenReturn(response);

        mockMvc.perform(put("/api/v1/clientes/123")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());

        verify(clienteService).update(eq("123"), any());
    }

    @Test
    void deberiaEliminarClienteExitosamente() throws Exception {

        doNothing().when(clienteService).delete("123");

        mockMvc.perform(delete("/api/v1/clientes/123"))
                .andExpect(status().isNoContent());

        verify(clienteService).delete("123");
    }
}