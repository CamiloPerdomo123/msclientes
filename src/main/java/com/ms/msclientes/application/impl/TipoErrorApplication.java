package com.ms.msclientes.application.impl;

import lombok.Getter;

@Getter
public enum TipoErrorApplication {

    EXISTE_CLIENTE("01", "Error el cliente ya existe"),
    CLIENTE_NO_ENCONTRADO("02", "El cliente no existe"),
    ;

    private final String codigo;
    private final String mensaje;

    TipoErrorApplication(final String codigo, final String mensaje) {
        this.codigo = "MSCLIENTE-" + codigo;
        this.mensaje = mensaje;
    }
}
