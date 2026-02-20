package com.ms.msclientes.infrastructure.persistence.repository;

import com.ms.msclientes.application.port.output.IClienteRepositoryAdapter;
import com.ms.msclientes.infrastructure.persistence.entity.ClienteEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ClienteRepositoryAdapterAdapter implements IClienteRepositoryAdapter {

    private final ClienteJpaRepository clienteJpaRepository;

    @Override
    public ClienteEntity save(ClienteEntity cliente) {
        return clienteJpaRepository.save(cliente);
    }

    @Override
    public Optional<ClienteEntity> findByIdentificacion(String identificacion) {
        return clienteJpaRepository.findByIdentificacion(identificacion);
    }

    @Override
    public List<ClienteEntity> findAll() {
        return clienteJpaRepository.findAll();
    }

    @Override
    public void delete(ClienteEntity cliente) {
        clienteJpaRepository.delete(cliente);
    }

    @Override
    public boolean existsByIdentificacion(String identificacion) {
        return clienteJpaRepository.existsByIdentificacion(identificacion);
    }
}
