CREATE TABLE personas
(
    id_persona     BIGSERIAL    PRIMARY KEY,
    nombre         VARCHAR(100) NOT NULL,
    genero         VARCHAR(20)  NOT NULL,
    edad           INTEGER      NOT NULL,
    identificacion VARCHAR(20)  NOT NULL UNIQUE,
    direccion      VARCHAR(200),
    telefono       VARCHAR(20)
);

CREATE TABLE clientes
(
    id_persona BIGINT PRIMARY KEY,
    cliente_id VARCHAR(50)  NOT NULL UNIQUE,
    contrasena VARCHAR(255) NOT NULL,
    estado     BOOLEAN      NOT NULL,

    CONSTRAINT fk_cliente_persona FOREIGN KEY (id_persona) REFERENCES personas (id_persona) ON DELETE CASCADE
);
