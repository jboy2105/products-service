# Evaluación Técnica - Proceso Analista TI Senior
# (WebFlux + Arquitectura Hexagonal)
# Por José Boy Castilla - s2785383

Microservicio reactivo para la gestión de productos desarrollado con Java 17, Spring Boot, Spring WebFlux, H2 (R2DBC) y Arquitectura Hexagonal.

## Tecnologías
- Java 17
- Spring Boot + Spring WebFlux
- Spring Data R2DBC + H2 Database (en memoria)
- Gradle
    - JUnit 5 + Mockito

## Endpoints
| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/products` | Crear producto |
| GET | `/api/products/{id}` | Obtener producto por ID |
| GET | `/api/products` | Listar todos los productos |
| PUT | `/api/products/{id}` | Actualizar producto |
| DELETE | `/api/products/{id}` | Eliminar producto |

## Cómo ejecutar
1. Clonar el repositorio.
2. Abrir en IntelliJ IDEA o ejecutar desde consola: `./gradlew bootRun`.
3. La base de datos H2 se inicializa automáticamente con `schema.sql` y `data.sql` (10 productos de prueba).

## Cómo ejecutar las pruebas
- Ejecutar desde consola: `./gradlew test` (o desde IntelliJ ejecutando `ProductServiceTest`).