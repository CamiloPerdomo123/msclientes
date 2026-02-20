package com.ms.msclientes.infrastructurecross.application;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ms.msclientes.application.port.interactor.IClienteEventPublisher;
import com.ms.msclientes.application.port.interactor.ILogging;
import com.ms.msclientes.domain.event.ClienteEventModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;
import software.amazon.awssdk.services.sqs.model.SendMessageRequest;

@Component
@RequiredArgsConstructor
public class ClienteEventPublisher implements IClienteEventPublisher {

    private final SqsAsyncClient sqsAsyncClient;
    private final ObjectMapper objectMapper;
    private final ILogging log;
    private final Setting setting;

    @Override
    public void publicar(ClienteEventModel event) {

        try {
            String body = objectMapper.writeValueAsString(event);

            SendMessageRequest request = SendMessageRequest.builder()
                    .queueUrl(setting.getUrlLocalSqs())
                    .messageBody(body)
                    .messageGroupId("cliente-group")
                    .build();

            sqsAsyncClient.sendMessage(request)
                    .whenComplete((response, error) -> {
                        if (error != null) {
                            log.error("Error enviando evento ClienteCreadoEvent", error);
                        } else {
                            log.info("Evento enviado correctamente. MessageId={}",
                                    response.messageId());
                        }
                    });

        } catch (JsonProcessingException e) {
            log.error("Error serializando ClienteCreadoEvent", e);
            throw new RuntimeException("Error serializando evento", e);
        }
    }
}
