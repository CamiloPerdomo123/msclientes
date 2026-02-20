package com.ms.msclientes.application.mapper;

import com.ms.msclientes.application.dto.in.ClienteRequestDto;
import com.ms.msclientes.application.dto.out.ClienteResponseDto;
import com.ms.msclientes.domain.model.ClienteModel;
import com.ms.msclientes.infrastructure.persistence.entity.ClienteEntity;
import org.springframework.stereotype.Component;

@Component
public class ClienteApplicationMapper {

    public ClienteModel toModel(ClienteRequestDto dto) {

        return ClienteModel.crear(
                dto.nombre(),
                dto.genero(),
                dto.edad(),
                dto.identificacion(),
                dto.direccion(),
                dto.telefono(),
                dto.contrasena()
        );
    }

    public ClienteResponseDto toResponse(ClienteModel model, String mensaje) {

        return new ClienteResponseDto(
                model.nombre(),
                model.clienteId(),
                model.estado(),
                mensaje
        );
    }

    public ClienteResponseDto mapToResponse(ClienteEntity cliente, String mensaje) {
        return new ClienteResponseDto(
                cliente.getNombre(),
                cliente.getClienteId(),
                cliente.getEstado(),
                mensaje
        );
    }
}