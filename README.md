# Diseño y consulta ORM

Proyecto de la Unidad 3 — Persistencia de Datos (UPS).

Sistema de inventario y órdenes de compra con Spring Data JPA, Hibernate y consultas JPQL.

## Requisitos

- Java 17
- Maven Wrapper incluido (`mvnw`)

## Ejecución

```bash
./mvnw test
./mvnw spring-boot:run
```

Consola H2: `http://localhost:8080/h2-console`  
JDBC URL: `jdbc:h2:mem:inventario_u3`

## Estructura

- `modelo/` — entidades JPA
- `repositorio/` — interfaces y consultas JPQL
- `config/` — datos de demostración (perfil `demo`)
