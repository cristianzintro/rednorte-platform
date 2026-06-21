# Diagrama de Arquitectura RedNorte

Este diagrama representa la arquitectura implementada en el proyecto RedNorte, integrando frontend, BFF, microservicios y persistencia en PostgreSQL mediante Docker.

```mermaid
flowchart LR

    Usuario[Usuario<br/>Paciente / Trabajador] --> Frontend[Frontend React + Vite<br/>Puerto 5173]

    Frontend --> BFF[BFF Service<br/>Spring Boot<br/>Puerto 8080]

    BFF --> Auth[Auth Service<br/>Spring Boot<br/>Puerto 8085]
    BFF --> Lista[Lista Espera Service<br/>Spring Boot<br/>Puerto 8082]

    Auth --> DBAuth[(PostgreSQL Docker<br/>rednorte_auth_db<br/>Puerto externo 5439)]
    Lista --> DBLista[(PostgreSQL Docker<br/>rednorte_lista_espera_db<br/>Puerto externo 5439)]

    DBAuth --> Usuarios[Tabla usuarios]
    DBLista --> Solicitudes[Tabla solicitudes]
    DBLista --> Doctores[Tabla doctores]
```

## Descripción

La arquitectura utiliza un frontend desarrollado en React/Vite, el cual se comunica únicamente con el BFF.  
El BFF centraliza las peticiones del frontend y las redirige hacia los microservicios correspondientes.

- Auth Service gestiona usuarios, login, roles y autenticación.
- Lista Espera Service gestiona solicitudes médicas, doctores y estados de atención.
- PostgreSQL se ejecuta mediante Docker, separando las bases de datos por microservicio.
- El frontend no consume directamente los microservicios, sino que accede a ellos mediante el BFF.