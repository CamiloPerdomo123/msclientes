package com.ms.msclientes.infrastructure.persistence.repository;

import com.ms.msclientes.infrastructure.persistence.entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClienteJpaRepository extends JpaRepository<ClienteEntity, Long> {

    Optional<ClienteEntity> findByIdentificacion(String identificacion);

    boolean existsByIdentificacion(String identificacion);
}
