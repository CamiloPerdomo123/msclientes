package com.ms.msclientes.domain.model;

import lombok.Getter;

@Getter
public enum TipoErrorDomain {

    NOMBRE_OBLIGATORIO("01", "Error, el nombre es obligatorio"),
    CLIENTE_MAYOR_EDAD("02", "Error, el cliente debe ser mayor de edad"),
    IDENTIFICACION_OBLIGATORIA("03", "Error, La identificación es obligatoria"),
    CONTRASENA_MINIMA("04", "La contraseña debe tener mínimo 6 caracteres")
    ;

    private final String codigo;
    private final String mensaje;

    TipoErrorDomain(final String codigo, final String mensaje) {
        this.codigo = "MSCLIENTE-" + codigo;
        this.mensaje = mensaje;
    }
}
