# Usamos imagen ligera de Java 21
FROM eclipse-temurin:21-jdk-alpine

# Carpeta de trabajo dentro del contenedor
WORKDIR /app

# Copiamos el jar generado
COPY build/libs/msclientes-0.0.1.jar app.jar

# Exponemos el puerto
EXPOSE 8085

# Comando para ejecutar la app
ENTRYPOINT ["java","-jar","app.jar"]
