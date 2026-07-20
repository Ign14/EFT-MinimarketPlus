# MiniMarket Plus — Backend

Backend REST para la gestión de un minimarket (productos, inventario, carrito, ventas y usuarios),
con autenticación y autorización basada en **JWT + roles**, documentación **OpenAPI/Swagger** y
respuestas **HATEOAS**. Incluye pruebas unitarias con cobertura.

## Tecnologías

- Java 17 · Spring Boot 3.4.1 · Maven
- Spring Security + JWT (JJWT 0.12.6) · BCrypt
- springdoc-openapi 2.7.0 (OpenAPI 3 + Swagger UI) · spring-boot-starter-hateoas
- Spring Data JPA · H2 (en memoria)
- JUnit 5 · Mockito · spring-security-test · JaCoCo

## Roles

- **CLIENTE**: consulta de productos y gestión de su carrito.
- **CAJERO**: operaciones de ventas e inventario.
- **ADMINISTRADOR**: gestión de usuarios y catálogo.

## Ejecución

```bash
./mvnw spring-boot:run
```

La aplicación queda en el puerto **8081**:

- Swagger UI: http://localhost:8081/swagger-ui/index.html
- OpenAPI (JSON): http://localhost:8081/v3/api-docs

Usuarios de prueba (datos de ejemplo cargados al iniciar): `admin/admin123`,
`cajero/cajero123`, `cliente/cliente123`.

## Pruebas

```bash
./mvnw test
```

Reportes en `target/surefire-reports/` y cobertura en `target/site/jacoco/index.html`.

## Seguridad

Autenticación con JWT (login que emite el token y un filtro que lo valida en cada petición),
autorización por roles con `@PreAuthorize` y reglas por URL, y contraseñas cifradas con BCrypt.
La clase `LdapIdaasConfig` documenta cómo se integraría, a futuro, un directorio LDAPS o un
proveedor de identidad externo (IDaaS) sin alterar la solución basada en JWT.

## Documentación de la API

Todos los controladores están anotados con OpenAPI (`@Tag`, `@Operation`, `@ApiResponses`) y los
recursos principales devuelven `EntityModel`/`CollectionModel` con enlaces HATEOAS
(`application/hal+json`).

## Estructura

```
src/main/java/com/minimarket
├── config       → OpenApiConfig, DataInitializer
├── controller   → endpoints REST (OpenAPI + HATEOAS)
├── entity       → entidades JPA
├── repository   → repositorios Spring Data JPA
├── service/impl → lógica de negocio (validaciones de stock e inventario)
└── security     → JWT, filtro, roles, LdapIdaasConfig, manejadores 401/403
```

## Autores

Bastian Conejeros · Ignacio Miño · Miguel Cabrillana
