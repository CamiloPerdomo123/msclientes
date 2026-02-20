package com.ms.msclientes.domain.model;

import com.ms.msclientes.domain.DomainException;
import org.springframework.http.HttpStatus;

import java.util.UUID;

public record ClienteModel(
        String nombre,
        String genero,
        Integer edad,
        String identificacion,
        String direccion,
        String telefono,
        String clienteId,
        String contrasena,
        Boolean estado
) {

    public static ClienteModel crear(
            String nombre,
            String genero,
            Integer edad,
            String identificacion,
            String direccion,
            String telefono,
            String contrasena
    ) {

        if (nombre == null || nombre.isBlank()) {
            throw new DomainException(
                    TipoErrorDomain.NOMBRE_OBLIGATORIO.getMensaje(),
                    TipoErrorDomain.NOMBRE_OBLIGATORIO.getCodigo(),
                    HttpStatus.BAD_REQUEST.value()
            );
        }

        if (edad == null || edad < 18) {
            throw new DomainException(
                    TipoErrorDomain.CLIENTE_MAYOR_EDAD.getMensaje(),
                    TipoErrorDomain.CLIENTE_MAYOR_EDAD.getCodigo(),
                    HttpStatus.BAD_REQUEST.value()
            );
        }

        if (identificacion == null || identificacion.isBlank()) {
            throw new DomainException(
                    TipoErrorDomain.IDENTIFICACION_OBLIGATORIA.getMensaje(),
                    TipoErrorDomain.IDENTIFICACION_OBLIGATORIA.getCodigo(),
                    HttpStatus.BAD_REQUEST.value()
            );
        }

        if (contrasena == null || contrasena.length() < 6) {
            throw new DomainException(
                    TipoErrorDomain.CONTRASENA_MINIMA.getMensaje(),
                    TipoErrorDomain.CONTRASENA_MINIMA.getCodigo(),
                    HttpStatus.BAD_REQUEST.value()
            );
        }

        return new ClienteModel(
                nombre,
                genero,
                edad,
                identificacion,
                direccion,
                telefono,
                UUID.randomUUID().toString(),
                contrasena,
                true
        );
    }
}
