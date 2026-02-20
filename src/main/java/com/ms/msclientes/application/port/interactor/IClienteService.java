package com.ms.msclientes.application.port.interactor;

import com.ms.msclientes.application.dto.in.ClienteRequestDto;
import com.ms.msclientes.application.dto.out.ClienteResponseDto;

import java.util.List;

public interface IClienteService {
    ClienteResponseDto create(ClienteRequestDto clienteRequestDto);

    ClienteResponseDto getByIdentificacion(String identificacion);

    List<ClienteResponseDto> getAll();

    ClienteResponseDto update(String identificacion, ClienteRequestDto request);

    void delete(String identificacion);
}