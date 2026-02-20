package com.ms.msclientes.application.port.output;

import com.ms.msclientes.infrastructure.persistence.entity.ClienteEntity;

import java.util.List;
import java.util.Optional;

public interface IClienteRepositoryAdapter {

    ClienteEntity save(ClienteEntity cliente);

    Optional<ClienteEntity> findByIdentificacion(String identificacion);

    List<ClienteEntity> findAll();

    void delete(ClienteEntity clienteEntity);

    boolean existsByIdentificacion(String identificacion);
}
