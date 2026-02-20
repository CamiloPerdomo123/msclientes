package com.ms.msclientes.application.port.interactor;

import com.ms.msclientes.domain.event.ClienteEventModel;

public interface IClienteEventPublisher {
    void publicar(ClienteEventModel event);
}
