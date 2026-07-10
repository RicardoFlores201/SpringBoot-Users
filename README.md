# Learning Users API

API REST desarrollada con **Java + Spring Boot + Spring Data JPA** para practicar el desarrollo backend por capas, operaciones CRUD, manejo de DTOs, validaciones, excepciones personalizadas y documentación con Swagger/OpenAPI.

Este proyecto utiliza una tabla existente en PostgreSQL llamada `users`, la cual contiene información de usuarios como nombre, email, país, username, followers y following.

---

## Tecnologías utilizadas

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* PostgreSQL
* Maven
* Lombok
* Bean Validation
* Swagger / OpenAPI con Springdoc
* Git / GitHub

  <p align="center">
  <a href="https://skillicons.dev">
    <img src="https://skillicons.dev/icons?i=maven,java,spring,git,github,postgres,idea,postman" />
  </a>
</p>

---

## Objetivo del proyecto

El objetivo de este proyecto es aprender y practicar una arquitectura backend profesional usando Spring Boot, separando responsabilidades en capas:

```txt
Controller  → Recibe peticiones HTTP y devuelve respuestas.
Service     → Contiene la lógica de negocio.
Repository  → Accede a la base de datos usando JPA.
Entity      → Representa la tabla de base de datos.
DTO         → Define los datos de entrada y salida de la API.
Mapper      → Convierte entidades a DTOs y DTOs a entidades.
Exception   → Maneja errores personalizados de forma centralizada.
```

---

## Arquitectura del proyecto

Estructura general:

```txt
src/main/java/com/testing/learning
│
├── config
│   └── OpenApiConfig.java
│
├── exception
│   ├── BadRequestException.java
│   ├── DuplicateResourceException.java
│   ├── ResourceNotFoundException.java
│   └── GlobalExceptionHandler.java
│
├── mapper
│   └── UserMapper.java
│
└── users
    │
    ├── controller
    │   └── UserController.java
    │
    ├── dto
    │   ├── UserDTO.java
    │   ├── UserRequestDTO.java
    │   └── ErrorResponseDTO.java
    │
    ├── entity
    │   └── UserEntity.java
    │
    ├── repository
    │   └── UserRepository.java
    │
    └── service
        ├── UserService.java
        └── impl
            └── UserServiceImpl.java
```

---

## Tabla utilizada

La API trabaja con una tabla llamada `users`.

Campos principales:

| Campo             | Tipo aproximado | Descripción                 |
| ----------------- | --------------- | --------------------------- |
| `id`              | `varchar(36)`   | Identificador tipo UUID     |
| `first_name`      | `varchar(100)`  | Nombre del usuario          |
| `last_name`       | `varchar(100)`  | Apellido del usuario        |
| `email`           | `varchar(100)`  | Correo electrónico          |
| `last_connection` | `varchar(100)`  | Última conexión del usuario |
| `country`         | `varchar(100)`  | País                        |
| `website`         | `varchar(100)`  | Sitio web                   |
| `username`        | `varchar(100)`  | Nombre de usuario           |
| `followers`       | `integer`       | Número de seguidores        |
| `following`       | `integer`       | Número de usuarios seguidos |

---

## Configuración importante

Como la tabla ya existe en PostgreSQL, Spring Boot no debe crear ni modificar la estructura de base de datos.

En `application.yaml` se recomienda usar:

```properties
spring:
  jpa:
    hibernate:
      ddl-auto: validate
```

También se puede usar:

```properties
spring:
  jpa:
    hibernate:
      ddl-auto: none
```

para validar que las entidades coincidan con las tablas existentes.

---

## Endpoints disponibles

Base URL:

```http
/api/v1/users
```

### Listar usuarios

```http
GET /api/v1/users
```

Obtiene todos los usuarios.

También permite filtros opcionales:

```http
GET /api/v1/users?country=Mexico
GET /api/v1/users?followers=1000
GET /api/v1/users?country=Mexico&followers=1000
```

---

### Buscar usuario por ID

```http
GET /api/v1/users/{id}
```

Ejemplo:

```http
GET /api/v1/users/652965db-1642-44d9-b4d0-69b50d51e588
```

---

### Buscar usuario por username

```http
GET /api/v1/users/username/{username}
```

Ejemplo:

```http
GET /api/v1/users/username/ricardo_flores
```

---

### Crear usuario

```http
POST /api/v1/users
```

Body de ejemplo:

```json
{
  "firstName": "Ricardo",
  "lastName": "Flores",
  "email": "ricardo.flores@example.com",
  "country": "Mexico",
  "website": "https://example.com",
  "username": "ricardo_flores",
  "followers": 0,
  "following": 0
}
```

El backend genera automáticamente:

* `id`
* `lastConnection`

Respuesta esperada:

```http
201 Created
```

---

### Actualizar usuario completo

```http
PUT /api/v1/users/{id}
```

Body de ejemplo:

```json
{
  "firstName": "Ricardo",
  "lastName": "Flores Actualizado",
  "email": "ricardo.updated@example.com",
  "country": "Mexico",
  "website": "https://updated.com",
  "username": "ricardo_updated",
  "followers": 100,
  "following": 50
}
```

Respuesta esperada:

```http
200 OK
```

---

### Eliminar usuario

```http
DELETE /api/v1/users/{id}
```

Respuesta esperada:

```http
204 No Content
```

---

## DTOs principales

### UserRequestDTO

DTO utilizado para crear o actualizar usuarios.

Campos:

```txt
firstName
lastName
email
country
website
username
followers
following
```

Este DTO representa los datos que el cliente puede enviar.

---

### UserDTO

DTO utilizado como respuesta de la API.

Campos:

```txt
id
firstName
lastName
email
country
website
username
followers
following
```

Este DTO representa los datos que el cliente puede recibir.

---

### ErrorResponseDTO

DTO estándar para respuestas de error.

Ejemplo:

```json
{
  "status": 404,
  "error": "Not Found",
  "message": "No existe un usuario con el id indicado",
  "path": "/api/v1/users/652965db-1642-44d9-b4d0-69b50d51e588"
}
```

---

## Manejo de errores

La API maneja errores personalizados usando excepciones y un `GlobalExceptionHandler`.

Excepciones principales:

| Excepción                    | Uso                                      | Código HTTP       |
| ---------------------------- | ---------------------------------------- | ----------------- |
| `BadRequestException`        | Datos inválidos o parámetros incorrectos | `400 Bad Request` |
| `ResourceNotFoundException`  | Recurso no encontrado                    | `404 Not Found`   |
| `DuplicateResourceException` | Email o username duplicado               | `409 Conflict`    |

---

## Validaciones

La API utiliza validaciones para evitar datos inválidos.

Ejemplos:

* El nombre no puede estar vacío.
* El apellido no puede estar vacío.
* El email debe tener formato válido.
* El username no puede estar vacío.
* Los followers no pueden ser negativos.
* Los following no pueden ser negativos.

---

## Swagger / OpenAPI

El proyecto incluye documentación con Swagger/OpenAPI usando Springdoc.

URLs disponibles en ambiente local:

```http
http://localhost:8080/swagger-ui.html
```

```http
http://localhost:8080/v3/api-docs
```

Swagger permite:

* Visualizar endpoints.
* Probar peticiones HTTP.
* Revisar request bodies.
* Revisar responses.
* Documentar modelos de entrada y salida.
* Documentar errores de la API.

---

## Configuración de Swagger

El proyecto cuenta con una clase de configuración OpenAPI para definir información general de la API:

```txt
Título
Versión
Descripción
```

También se documentan endpoints usando anotaciones como:

```java
@Tag
@Operation
@ApiResponse
@Schema
```

---

## Ejecución del proyecto

Clonar el repositorio:

```bash
git clone <url-del-repositorio>
```

Entrar al proyecto:

```bash
cd learning
```

Ejecutar la aplicación:

```bash
mvn spring-boot:run
```

O desde el IDE ejecutando la clase principal:

```txt
LearningApplication.java
```

---

## Pruebas con Postman

Se recomienda probar los endpoints en Postman usando la base URL:

```http
http://localhost:8080/api/v1/users
```

Ejemplos:

```http
GET http://localhost:8080/api/v1/users
GET http://localhost:8080/api/v1/users?country=Mexico
POST http://localhost:8080/api/v1/users
PUT http://localhost:8080/api/v1/users/{id}
PATCH http://localhost:8080/api/v1/users/{id}
DELETE http://localhost:8080/api/v1/users/{id}
```

---

## Buenas prácticas aplicadas

En este proyecto se practicaron las siguientes buenas prácticas:

* Separación por capas.
* Uso de DTOs para entrada y salida de datos.
* Uso de Mapper para transformar objetos.
* Uso de Repository con Spring Data JPA.
* Uso de excepciones personalizadas.
* Manejo centralizado de errores.
* Uso de códigos HTTP adecuados.
* Documentación con Swagger/OpenAPI.
* Uso de rutas versionadas `/api/v1`.
* Uso de UUID como identificador.
* Evitar exponer directamente entidades al cliente.
* Evitar retornar `null` desde el service.
* Uso de Pull Requests para integrar cambios.

---

## Flujo de trabajo con Git

Flujo recomendado:

```bash
git checkout main
git pull origin main
git checkout -b nombre-de-la-rama
```

Después de realizar cambios:

```bash
git status
git add .
git commit -m "tipo: descripción del cambio"
git push origin nombre-de-la-rama
```

Luego se crea un Pull Request desde GitHub hacia `main`.

Ejemplo de commit:

```bash
git commit -m "docs: add Swagger/OpenAPI documentation"
```

---

## Estado del proyecto

Estado actual:

```txt
CRUD de usuarios implementado.
Filtros por país y followers implementados.
Manejo de errores implementado.
Swagger/OpenAPI configurado.
README agregado.
```

---

## Próximos pasos

Posibles mejoras futuras:

* Agregar paginación y ordenamiento.
* Agregar tests unitarios con JUnit y Mockito.
* Agregar tests de integración.
* Agregar perfiles `dev` y `prod`.
* Agregar Docker.
* Agregar Spring Security.
* Agregar autenticación con JWT.
* Agregar Flyway para control de migraciones.
* Mejorar manejo de fechas usando `LocalDateTime`.
* Separar DTOs por caso de uso: create, update, patch y response.

---

## Autor

Proyecto desarrollado como práctica de aprendizaje backend con Java, Spring Boot y JPA.
