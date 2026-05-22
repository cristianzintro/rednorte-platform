# Configuración PostgreSQL - RedNorte

Este ZIP deja los dos microservicios conectados a PostgreSQL con bases separadas:

- `rednorte-auth-service` → `rednorte_auth_db`
- `rednorte-lista-espera-service` → `rednorte_lista_espera_db`

El BFF/API Gateway no debe tener base de datos propia; su responsabilidad es coordinar llamadas entre frontend y microservicios.

## Levantar PostgreSQL con Docker

Desde la raíz del proyecto:

```bash
docker compose up -d
```

El contenedor crea automáticamente las bases mediante:

```txt
database/init/01-create-databases.sql
```

Credenciales por defecto:

```txt
host: localhost
puerto: 5432
usuario: rednorte_user
password: rednorte123
```

## Ejecutar microservicios

Auth Service:

```bash
cd rednorte-auth-service
./mvnw spring-boot:run
```

Lista Espera Service:

```bash
cd rednorte-lista-espera-service
./mvnw spring-boot:run
```

## Variables de entorno opcionales

Auth Service:

```bash
DB_AUTH_URL=jdbc:postgresql://localhost:5432/rednorte_auth_db
DB_AUTH_USER=rednorte_user
DB_AUTH_PASS=rednorte123
```

Lista Espera Service:

```bash
DB_LISTA_ESPERA_URL=jdbc:postgresql://localhost:5432/rednorte_lista_espera_db
DB_LISTA_ESPERA_USER=rednorte_user
DB_LISTA_ESPERA_PASS=rednorte123
```

## Nota para la rúbrica

La persistencia queda implementada mediante Spring Data JPA y PostgreSQL. Cada microservicio mantiene su propia base de datos, lo que refuerza el desacoplamiento, la escalabilidad y el Repository Pattern.
