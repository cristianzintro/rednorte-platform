# Componentes oficiales RedNorte

## Proyecto

RedNorte es una plataforma para gestionar listas de espera hospitalarias mediante una arquitectura basada en microservicios.

## Componentes obligatorios

| Componente | Tecnología | Responsabilidad |
|---|---|---|
| Frontend | React + Vite | Interfaz de usuario para interactuar con la plataforma |
| BFF | Java Spring Boot + Maven | Centralizar la comunicación entre el frontend y los microservicios |
| Auth Service | Java Spring Boot + JPA | Gestionar usuarios, registro e inicio de sesión |
| Lista Espera Service | Java Spring Boot + JPA | Gestionar solicitudes médicas y listas de espera |
| PostgreSQL local | Docker + PostgreSQL | Persistencia de datos local para los microservicios |

## Componentes opcionales

| Componente | Motivo |
|---|---|
| Reasignación Service | Puede presentarse como mejora o avance adicional, pero no será el foco principal de la entrega mínima |

## Decisión técnica

Para cumplir con la pauta de la Evaluación Parcial N°3, el proyecto se organizará en un frontend, un BFF y dos microservicios principales.

La persistencia se realizará con PostgreSQL local levantado mediante Docker, y los servicios backend usarán JPA, Entities, Repositories, Services y Controllers.

AWS, Aurora y despliegue en la nube se consideran mejoras futuras, no requisitos obligatorios para esta entrega.