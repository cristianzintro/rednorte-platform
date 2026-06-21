# RedNorte Platform

Plataforma basada en microservicios para la gestión de listas de espera hospitalarias del Servicio de Salud RedNorte.

## Descripción general

RedNorte es una solución desarrollada para mejorar la gestión de solicitudes médicas, listas de espera y reasignación de citas dentro de una red de salud pública. El sistema permite separar responsabilidades mediante frontend, Backend For Frontend y microservicios independientes.

## Componentes del proyecto

- rednorte-fronten: Frontend desarrollado con React + Vite.
- rednorte-bff-service: Backend For Frontend encargado de centralizar la comunicación entre el frontend y los microservicios.
- rednorte-auth-service: Microservicio de autenticación y gestión de usuarios.
- rednorte-lista-espera-services: Microservicio para administrar solicitudes médicas y estados de lista de espera.
- rednorte-reasignacion-service: Microservicio orientado a gestionar cambios de estado y reasignación de solicitudes.
- docker-compose.yml: Archivo de apoyo para infraestructura local.

## Arquitectura general

El sistema utiliza una arquitectura basada en microservicios, donde cada componente cumple una responsabilidad específica.

Flujo principal:

Frontend React/Vite  
→ Backend For Frontend  
→ Microservicios  
→ Bases de datos PostgreSQL

## Tecnologías utilizadas

- React
- Vite
- JavaScript
- CSS
- Spring Boot
- Maven
- JPA
- PostgreSQL
- GitHub
- GitHub Flow
- Docker Compose

## Puertos utilizados

- Frontend: http://localhost:5173
- BFF Service: http://localhost:8080
- Auth Service: http://localhost:8081
- Lista Espera Service: http://localhost:8082
- Reasignación Service: http://localhost:8083

## Bases de datos

- rednorte_auth_db
- rednorte_lista_espera_db
- rednorte_reasignacion_db

## Ejecución del backend

Cada microservicio puede ejecutarse desde IntelliJ IDEA mediante su clase principal de Spring Boot.

Orden recomendado:

1. PostgreSQL
2. rednorte-auth-service
3. rednorte-lista-espera-services
4. rednorte-reasignacion-service
5. rednorte-bff-service

## Ejecución del frontend

Desde la carpeta del frontend:

cd rednorte-fronten

Instalar dependencias:

npm install

Ejecutar en desarrollo:

npm run dev

La aplicación queda disponible en:

http://localhost:5173

## Estrategia de versionamiento

El proyecto fue versionado en GitHub utilizando GitHub Flow. Se trabajó mediante ramas feature para organizar el desarrollo de componentes, microservicios y mejoras del frontend, integrando posteriormente los cambios hacia la rama main.

## Patrones aplicados

- Repository Pattern para separar el acceso a datos.
- Service Layer para centralizar la lógica de negocio.
- DTO para transportar datos entre capas sin exponer directamente las entidades.
- BFF para centralizar la comunicación entre frontend y backend.
- Arquitectura en microservicios para separar responsabilidades y mejorar escalabilidad.

## Estado del proyecto

El proyecto cuenta con frontend funcional, servicios backend ejecutables, conexión con PostgreSQL, documentación básica, estructura Maven y evidencias de versionamiento colaborativo.