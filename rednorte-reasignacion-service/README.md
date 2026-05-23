# RedNorte Reasignación Service

Microservicio para la **reasignación automática de citas médicas** del proyecto RedNorte.

## Objetivo

Este servicio permite marcar una cita como **No-Show** y reasignar automáticamente esa hora médica a un paciente que esté en lista de espera, usando como criterio principal:

1. Misma especialidad.
2. Mayor prioridad.
3. Fecha de solicitud más antigua.

## Tecnologías

- Java 17
- Spring Boot
- Maven
- Spring Web
- Spring Data JPA
- H2 para pruebas locales
- PostgreSQL preparado para integración futura
- JaCoCo para cobertura de pruebas

## Cómo ejecutar

Desde la carpeta del microservicio:

```bash
mvn spring-boot:run
```

El servicio corre en:

```bash
http://localhost:8082
```

## Endpoints principales

### Verificar servicio

```http
GET http://localhost:8082/api/reasignaciones/health
```

### Crear cita

```http
POST http://localhost:8082/api/reasignaciones/citas
Content-Type: application/json

{
  "pacienteId": 101,
  "especialidad": "Cardiologia",
  "fechaHora": "2026-05-20T10:00:00"
}
```

### Crear solicitud de espera

```http
POST http://localhost:8082/api/reasignaciones/solicitudes-espera
Content-Type: application/json

{
  "pacienteId": 202,
  "especialidad": "Cardiologia",
  "prioridad": 5
}
```

### Marcar No-Show y reasignar

```http
POST http://localhost:8082/api/reasignaciones/no-show/1
```

### Listar citas

```http
GET http://localhost:8082/api/reasignaciones/citas
```

### Listar solicitudes de espera

```http
GET http://localhost:8082/api/reasignaciones/solicitudes-espera
```

### Listar reasignaciones realizadas

```http
GET http://localhost:8082/api/reasignaciones
```

## Prueba rápida en Postman

1. Ejecuta el backend.
2. Usa:

```http
GET http://localhost:8082/api/reasignaciones/citas
```

3. Luego ejecuta:

```http
POST http://localhost:8082/api/reasignaciones/no-show/1
```

4. El sistema debería reasignar la cita al paciente con mayor prioridad.

## Cómo agregar al proyecto RedNorte

Desde la carpeta principal del proyecto:

```bash
cd C:\Proyectos\rednorte-platform
```

Copia la carpeta:

```bash
rednorte-reasignacion-service
```

Luego entra al servicio:

```bash
cd rednorte-reasignacion-service
mvn spring-boot:run
```

## Rama sugerida con GitHub Flow

```bash
git checkout main
git pull origin main
git checkout -b feature/reasignacion-service
git add .
git commit -m "feat: agregar microservicio de reasignacion"
git push origin feature/reasignacion-service
```

Después se crea el Pull Request desde GitHub Web hacia `main`.
