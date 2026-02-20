package com.ms.msclientes.domain.enums;

import lombok.Getter;

@Getter
public enum VariablesEnmus {
    INFO_USUARIO_CREADO("Cliente guardado correctamente"),
    INFO_USUARIO_ENCONTRADO("Cliente encontrado correctamente"),
    INFO_USUARIO_EDITADO("Cliente editado correctamente"),
    ;

    private final String mensaje;

    VariablesEnmus(final String mensaje) {
        this.mensaje = mensaje;
    }
}
