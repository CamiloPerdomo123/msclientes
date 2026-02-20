package com.ms.msclientes.infrastructurecross.application;

import com.ms.msclientes.application.port.interactor.IClienteEventPublisher;
import com.ms.msclientes.domain.event.ClienteEventModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@RequiredArgsConstructor
@Component
public class ClienteEventListener {

    private final IClienteEventPublisher clienteEventPublisher;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleClienteCreado(ClienteEventModel event) {

        clienteEventPublisher.publicar(event);
    }
}
