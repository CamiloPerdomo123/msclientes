package com.ms.msclientes.application.impl;

import com.ms.msclientes.application.ApplicationException;
import com.ms.msclientes.application.dto.in.ClienteRequestDto;
import com.ms.msclientes.application.dto.out.ClienteResponseDto;
import com.ms.msclientes.application.mapper.ClienteApplicationMapper;
import com.ms.msclientes.application.port.interactor.IClienteService;
import com.ms.msclientes.application.port.output.IClienteRepositoryAdapter;
import com.ms.msclientes.domain.event.ClienteEventModel;
import com.ms.msclientes.domain.model.ClienteModel;
import com.ms.msclientes.infrastructure.persistence.entity.ClienteEntity;
import com.ms.msclientes.domain.enums.VariablesEnmus;
import com.ms.msclientes.infrastructure.persistence.mapper.ClientePersistenceMapper;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Transactional
@Service
public class ClienteService implements IClienteService {

    private final IClienteRepositoryAdapter clienteRepository;
    private final ApplicationEventPublisher eventPublisher;
    private final ClienteApplicationMapper clienteApplicationMapper;
    private final ClientePersistenceMapper clientePersistenceMapper;

    @Override
    public ClienteResponseDto create(ClienteRequestDto clienteRequestDto) {

        this.validarClienteExistente(clienteRequestDto.identificacion());

        ClienteModel model = clienteApplicationMapper.toModel(clienteRequestDto);

        ClienteEntity entity = clientePersistenceMapper.toEntity(model);

        ClienteEntity saved = clienteRepository.save(entity);

        ClienteModel savedModel = clientePersistenceMapper.toModel(saved);

        eventPublisher.publishEvent(
                new ClienteEventModel(
                        savedModel.clienteId(),
                        savedModel.nombre(),
                        savedModel.identificacion(),
                        savedModel.estado(),
                        clienteRequestDto.tipoCuenta()
                )
        );

        return clienteApplicationMapper.toResponse(
                savedModel,
                VariablesEnmus.INFO_USUARIO_CREADO.getMensaje()
        );
    }

    @Transactional(readOnly = true)
    @Override
    public ClienteResponseDto getByIdentificacion(String identificacion) {
        ClienteEntity cliente = clienteRepository
                .findByIdentificacion(identificacion)
                .orElseThrow(() -> new ApplicationException(
                        TipoErrorApplication.CLIENTE_NO_ENCONTRADO.getMensaje(),
                        TipoErrorApplication.CLIENTE_NO_ENCONTRADO.getCodigo(),
                        HttpStatus.NOT_FOUND
                ));

        return clienteApplicationMapper.mapToResponse(cliente, VariablesEnmus.INFO_USUARIO_ENCONTRADO.getMensaje());
    }

    @Override
    public List<ClienteResponseDto> getAll() {
        return clienteRepository.findAll()
                .stream()
                .map(cliente -> clienteApplicationMapper.mapToResponse(cliente, "OK"))
                .toList();
    }

    @Override
    public ClienteResponseDto update(String identificacion, ClienteRequestDto request) {
        ClienteEntity cliente = clienteRepository
                .findByIdentificacion(identificacion)
                .orElseThrow(() -> new ApplicationException(
                        TipoErrorApplication.CLIENTE_NO_ENCONTRADO.getMensaje(),
                        TipoErrorApplication.CLIENTE_NO_ENCONTRADO.getCodigo(),
                        HttpStatus.NOT_FOUND
                ));

        cliente.setNombre(request.nombre());
        cliente.setGenero(request.genero());
        cliente.setEdad(request.edad());
        cliente.setDireccion(request.direccion());
        cliente.setTelefono(request.telefono());
        cliente.setEstado(request.estado());

        ClienteEntity updated = clienteRepository.save(cliente);

        return clienteApplicationMapper.mapToResponse(updated, VariablesEnmus.INFO_USUARIO_EDITADO.getMensaje());
    }

    @Override
    public void delete(String identificacion) {
        ClienteEntity cliente = clienteRepository
                .findByIdentificacion(identificacion)
                .orElseThrow(() -> new ApplicationException(
                        TipoErrorApplication.CLIENTE_NO_ENCONTRADO.getMensaje(),
                        TipoErrorApplication.CLIENTE_NO_ENCONTRADO.getCodigo(),
                        HttpStatus.NOT_FOUND
                ));

        clienteRepository.delete(cliente);
    }

    private void validarClienteExistente(String identificacion) {

        if (clienteRepository.existsByIdentificacion(identificacion)) {
            throw new ApplicationException(
                    TipoErrorApplication.EXISTE_CLIENTE.getMensaje(),
                    TipoErrorApplication.EXISTE_CLIENTE.getCodigo(),
                    HttpStatus.BAD_REQUEST
            );
        }
    }

}
