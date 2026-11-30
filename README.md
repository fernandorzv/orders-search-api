# orders-search-api

API de clientes y búsqueda de pedidos con Java 17, Spring Boot y MongoDB. Examen técnico de Liverpool.

## Requisitos

Docker.

## Cómo levantarlo

    docker compose up --build -d

- Customers (8081): crear, consultar, actualizar y eliminar clientes.
- Orders (8083): búsqueda de pedidos por texto.
- Addresses (8082): solo la estructura del módulo, sin implementar.

## Base de datos

MongoDB 7, sin usuario ni contraseña (solo local).

    mongodb://localhost:27017/liverpool

Base: liverpool. Colección de clientes: clientes. Dentro de Docker las APIs se conectan con mongodb://mongodb:27017/liverpool (variable MONGODB_URI).

## Para probarlo

- Swagger de Customers: http://localhost:8081/swagger-ui/index.html
- Swagger de Orders: http://localhost:8083/swagger-ui/index.html
- Peticiones de ejemplo: docs/requests.http (extensión REST Client de VS Code)
