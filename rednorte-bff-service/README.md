# rednorte-bff-service

Backend For Frontend de RedNorte. 
Se ejecuta en el puerto 8080 y centraliza el consumo del frontend 
hacia los microservicios internos.

## Servicios internos

- Auth Service: http://localhost:8081
- Lista Espera Service: http://localhost:8082
- Reasignación Service: http://localhost:8083

## Ejecutar

```powershell
mvn spring-boot:run
```

## Pruebas rápidas

```powershell
Invoke-WebRequest -Uri "http://localhost:8080/api/bff/health" -Method GET
Invoke-WebRequest -Uri "http://localhost:8080/api/doctores/resumen-especialidades" -Method GET
Invoke-WebRequest -Uri "http://localhost:8080/api/auth/login" -Method POST -ContentType "application/json" -Body '{"identificador":"paciente@rednorte.cl","password":"password"}'
```
