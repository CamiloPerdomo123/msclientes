package com.ms.msclientes.application.port.input;

import com.ms.msclientes.application.dto.in.ClienteRequestDto;
import com.ms.msclientes.application.dto.out.ClienteResponseDto;
import org.springframework.http.ResponseEntity;

public interface IClienteController {
    ResponseEntity<ClienteResponseDto> create(ClienteRequestDto clienteRequestDto);
}
