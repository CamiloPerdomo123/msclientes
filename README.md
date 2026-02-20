# 🏦 Banco Ecuador - Microservicios Clientes & Cuenta

Proyecto desarrollado con Spring Boot 3, PostgreSQL, Docker y LocalStack (SQS).

---

# 🚀 Ejecución del Proyecto en Docker

> ⚠️ Todos los comandos deben ejecutarse en **PowerShell (Windows)**.

---

## 1️⃣ Enviar el archivo docker-compose.yml

Se envia el archivo:

docker-compose.yml

Este archivo contiene la configuración de:

- PostgreSQL
- LocalStack (SQS)
- msclientes
- mscuenta

---

## 2️⃣ Cargar las imágenes de los microservicios

Desde la raíz del proyecto ejecutar:

### Construir imagen de mscuenta

```powershell
docker build -t mscuenta:1.0 ./mscuenta
```
### Construir imagen de msclientes

```powershell
docker build -t msclientes:1.0 ./msclientes
```
## 3️⃣ Correr Docker Compose para tomar las imágenes

```powershell
docker compose up -d
```

## 4️⃣ Crear la cola SQS (OBLIGATORIO)

```powershell
aws --endpoint-url=http://localhost:4566 sqs create-queue --queue-name sqs-banco-ecuador-devsu.fifo --attributes FifoQueue=true,ContentBasedDeduplication=true
```

El ambiente queda completamente configurado.

Ya puedes realizar las pruebas del microservicio.

Se envía el script de Postman para que realice las pruebas directamente desde el ambiente Docker.

Importar la colección en Postman y ejecutar los endpoints correspondientes.