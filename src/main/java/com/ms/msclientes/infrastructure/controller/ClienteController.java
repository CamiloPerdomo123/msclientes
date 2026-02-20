package com.ms.msclientes.infrastructure.controller;

import com.ms.msclientes.application.dto.in.ClienteRequestDto;
import com.ms.msclientes.application.dto.out.ClienteResponseDto;
import com.ms.msclientes.application.port.input.IClienteController;
import com.ms.msclientes.application.port.interactor.IClienteService;
import com.ms.msclientes.application.port.interactor.ILogging;
import com.ms.msclientes.infrastructurecross.metricas.JsonUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/api/v1/clientes")
@RestController
public class ClienteController implements IClienteController {

    private final IClienteService clienteService;
    private final ILogging logging;

    @PostMapping()
    @Override
    public ResponseEntity<ClienteResponseDto> create(@Valid @RequestBody ClienteRequestDto clienteRequestDto) {

        logging.info("INICIO | Classname: {} | Method: create | cedula: {}",
                this.getClass().getSimpleName(),
                clienteRequestDto.identificacion());

        Instant inicio = Instant.now();

        ClienteResponseDto response = clienteService.create(clienteRequestDto);

        Instant fin = Instant.now();
        Duration duracion = Duration.between(inicio, fin);

        logging.info("FIN | Classname: {} | Method: create | cedula: {} | tiempo respuesta: {} ms | response: {}",
                this.getClass().getSimpleName(),
                clienteRequestDto.identificacion(),
                duracion.toMillis(),
                JsonUtil.getInstance().toJson(response)
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{identificacion}")
    public ResponseEntity<ClienteResponseDto> getByIdentificacion(@PathVariable String identificacion) {

        logging.info("INICIO | Classname: {} | Method: getByIdentificacion | cedula: {}",
                this.getClass().getSimpleName(),
                identificacion);

        Instant inicio = Instant.now();

        ClienteResponseDto response = clienteService.getByIdentificacion(identificacion);

        Instant fin = Instant.now();
        Duration duracion = Duration.between(inicio, fin);

        logging.info("FIN | Classname: {} | Method: getByIdentificacion | cedula: {} | tiempo respuesta: {} ms | response: {}",
                this.getClass().getSimpleName(),
                identificacion,
                duracion.toMillis(),
                JsonUtil.getInstance().toJson(response)
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping()
    public ResponseEntity<List<ClienteResponseDto>> getAll() {

        logging.info("INICIO | Classname: {} | Method: getAll | OBTENER TODOS LOS CLIENTES",
                this.getClass().getSimpleName());

        Instant inicio = Instant.now();

        List<ClienteResponseDto> response = clienteService.getAll();

        Instant fin = Instant.now();
        Duration duracion = Duration.between(inicio, fin);

        logging.info("FIN | Classname: {} | Method: getAll | tiempo respuesta: {} ms | response: {}",
                this.getClass().getSimpleName(),
                duracion.toMillis(),
                JsonUtil.getInstance().toJson(response)
        );

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{identificacion}")
    public ResponseEntity<ClienteResponseDto> update(@PathVariable String identificacion, @Valid @RequestBody ClienteRequestDto request) {

        logging.info("INICIO | Classname: {} | Method: update | cedula: {}",
                this.getClass().getSimpleName(),
                identificacion);

        Instant inicio = Instant.now();

        ClienteResponseDto response = clienteService.update(identificacion, request);

        Instant fin = Instant.now();
        Duration duracion = Duration.between(inicio, fin);

        logging.info("FIN | Classname: {} | Method: update | cedula: {} | tiempo respuesta: {} ms | response: {}",
                this.getClass().getSimpleName(),
                identificacion,
                duracion.toMillis(),
                JsonUtil.getInstance().toJson(response)
        );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{identificacion}")
    public ResponseEntity<Void> delete(@PathVariable String identificacion) {

        logging.info("INICIO | Classname: {} | Method: delete | cedula: {}",
                this.getClass().getSimpleName(),
                identificacion);

        Instant inicio = Instant.now();

        clienteService.delete(identificacion);

        Instant fin = Instant.now();
        Duration duracion = Duration.between(inicio, fin);

        logging.info("FIN | Classname: {} | Method: delete | cedula: {} | tiempo respuesta: {} ms | Socio eliminado",
                this.getClass().getSimpleName(),
                identificacion,
                duracion.toMillis()
        );

        return ResponseEntity.noContent().build();
    }
}
