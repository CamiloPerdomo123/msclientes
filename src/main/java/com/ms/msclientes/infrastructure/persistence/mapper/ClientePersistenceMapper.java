package com.ms.msclientes.infrastructure.persistence.mapper;

import com.ms.msclientes.domain.model.ClienteModel;
import com.ms.msclientes.infrastructure.persistence.entity.ClienteEntity;
import org.springframework.stereotype.Component;

@Component
public class ClientePersistenceMapper {

    public ClienteEntity toEntity(ClienteModel model) {
        return ClienteEntity.builder()
                .clienteId(model.clienteId())
                .nombre(model.nombre())
                .genero(model.genero())
                .edad(model.edad())
                .identificacion(model.identificacion())
                .direccion(model.direccion())
                .telefono(model.telefono())
                .contrasena(model.contrasena())
                .estado(model.estado())
                .build();
    }

    public ClienteModel toModel(ClienteEntity entity) {
        return new ClienteModel(
                entity.getNombre(),
                entity.getGenero(),
                entity.getEdad(),
                entity.getIdentificacion(),
                entity.getDireccion(),
                entity.getTelefono(),
                entity.getClienteId(),
                entity.getContrasena(),
                entity.getEstado()
        );
    }
}