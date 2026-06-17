# Availability Service

## Descripción General

Availability Service es un microservicio desarrollado con Spring Boot que forma parte de la Plataforma de Reservaciones Hoteleras basada en Arquitectura Orientada a Servicios (SOA) y Microservicios.

Su función principal es administrar la disponibilidad de habitaciones de los hoteles registrados en la plataforma, permitiendo consultar, registrar, actualizar y desactivar disponibilidades para fechas específicas.

Este servicio trabaja de forma independiente y se comunica con otros microservicios del ecosistema mediante APIs REST.

---

## Objetivo

Gestionar la disponibilidad de habitaciones por hotel, fecha y tipo de habitación, proporcionando información actualizada para los procesos de reservación.

---

## Tecnologías Utilizadas

* Java 21
* Spring Boot 4.0.6
* Spring Web
* Spring Data JPA
* PostgreSQL
* Maven
* Jakarta Validation
* Swagger / OpenAPI
* Docker
* Lombok

---

## Configuración del Proyecto

### Información General

| Propiedad     | Valor                   |
| ------------- | ----------------------- |
| Group         | com.hotelplatform       |
| Artifact      | availability-service    |
| Nombre        | availability-service    |
| Puerto        | 8082                    |
| Base de Datos | availability_service_db |

---

## Arquitectura del Proyecto

```text
availability-service
│
├── controller
│   └── AvailabilityController
│
├── dto
│   ├── AvailabilityRequestDTO
│   └── AvailabilityResponseDTO
│
├── entity
│   └── Availability
│
├── exception
│   └── GlobalExceptionHandler
│
├── repository
│   └── AvailabilityRepository
│
├── service
│   └── AvailabilityService
│
├── AvailabilityServiceApplication
│
└── resources
    └── application.properties
```

---

## Modelo de Datos

### Entidad Availability

| Campo          | Tipo      |
| -------------- | --------- |
| id             | Long      |
| hotelId        | Long      |
| roomType       | String    |
| availableDate  | LocalDate |
| totalRooms     | Integer   |
| availableRooms | Integer   |
| active         | Boolean   |

---

## Funcionalidades Implementadas

### CRUD Completo

* Crear disponibilidad.
* Consultar todas las disponibilidades.
* Consultar disponibilidad por ID.
* Actualizar disponibilidad.
* Eliminación lógica mediante el campo active.

---

### DTOs

Se implementaron DTOs para desacoplar la entidad interna de la API REST.

#### Request DTO

```java
AvailabilityRequestDTO
```

#### Response DTO

```java
AvailabilityResponseDTO
```

---

### Validaciones

Se implementaron validaciones utilizando Jakarta Validation.

Validaciones aplicadas:

* @NotNull
* @NotBlank
* @Size
* @Min
* @FutureOrPresent

Ejemplos:

* El ID del hotel es obligatorio.
* El tipo de habitación es obligatorio.
* La fecha debe ser actual o futura.
* Las habitaciones disponibles no pueden ser negativas.
* Las habitaciones disponibles no pueden ser mayores al total de habitaciones.

---

### Manejo Global de Excepciones

Se implementó un manejador global mediante:

```java
@RestControllerAdvice
```

Manejo de errores:

* Recursos no encontrados.
* Errores de validación.
* Solicitudes inválidas.
* Excepciones generales.

---

## Endpoints Disponibles

### Health Check

```http
GET /api/availabilities/health
```

Respuesta:

```text
Availability Service is running
```

---

### Obtener todas las disponibilidades

```http
GET /api/availabilities
```

---

### Obtener disponibilidad por ID

```http
GET /api/availabilities/{id}
```

---

### Crear disponibilidad

```http
POST /api/availabilities
```

Ejemplo:

```json
{
  "hotelId": 1,
  "roomType": "Habitación Doble",
  "availableDate": "2026-06-20",
  "totalRooms": 10,
  "availableRooms": 6
}
```

---

### Actualizar disponibilidad

```http
PUT /api/availabilities/{id}
```

---

### Eliminar disponibilidad

```http
DELETE /api/availabilities/{id}
```

La eliminación es lógica y actualiza:

```text
active = false
```

---

## Base de Datos

### Crear Base de Datos

```sql
CREATE DATABASE availability_service_db;
```

### Tabla Generada

```text
availabilities
```

La tabla es creada automáticamente por Hibernate utilizando:

```properties
spring.jpa.hibernate.ddl-auto=update
```

---

## Swagger / OpenAPI

Documentación disponible en:

```text
http://localhost:8082/swagger-ui/index.html
```

Documentación JSON:

```text
http://localhost:8082/v3/api-docs
```

---

## Docker

### Construcción del JAR

```bash
./mvnw clean package
```

Windows:

```powershell
.\mvnw.cmd clean package
```

### Construcción de la Imagen

```bash
docker build -t availability-service:latest .
```

### Verificar Imagen

```bash
docker images
```

### Ejecutar Contenedor

```bash
docker run -p 8082:8082 availability-service:latest
```

---

## Resultados de Implementación

Durante el desarrollo se verificó correctamente:

* Conexión a PostgreSQL.
* Generación automática de tablas.
* CRUD completo mediante Postman.
* Persistencia de datos.
* Validaciones de entrada.
* Manejo global de excepciones.
* Documentación Swagger.
* Construcción exitosa del archivo JAR.
* Construcción exitosa de la imagen Docker.

---

## Conclusiones

Availability Service cumple satisfactoriamente con los requerimientos definidos para la gestión de disponibilidad hotelera dentro de la plataforma de reservaciones. El microservicio implementa una arquitectura por capas, validaciones robustas, manejo centralizado de errores y persistencia de datos en PostgreSQL, proporcionando una base sólida para la integración futura con los microservicios de Reservaciones, Pagos y Confirmaciones.

---

## Autor

Proyecto académico: Plataforma de Reservaciones Hoteleras basada en Microservicios.

Universidad Politécnica de Tapachula

Ingeniería en Software
