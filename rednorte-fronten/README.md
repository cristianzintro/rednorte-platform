# RedNorte Frontend

Frontend desarrollado en React + Vite para la plataforma RedNorte, orientada a la gestión de listas de espera hospitalarias, autenticación de pacientes/trabajadores y visualización de solicitudes médicas.

## Tecnologías utilizadas

- React
- Vite
- JavaScript
- CSS
- NPM
- API REST

## Estructura del proyecto

src/
- assets/
- components/
  - atoms/
  - molecules/
  - organisms/
  - pages/
- data/
- utils/

## Instalación

Desde la carpeta principal del proyecto, ingresar a la carpeta del frontend:

cd rednorte-fronten

Luego instalar dependencias:

npm install

## Ejecución en desarrollo

Para iniciar el frontend:

npm run dev

La aplicación queda disponible en:

http://localhost:5173/

## Backend requerido

Antes de ejecutar el frontend, deben estar activos los siguientes servicios backend:

- BFF Service: http://localhost:8080
- Auth Service: http://localhost:8081
- Lista Espera Service: http://localhost:8082
- Reasignación Service: http://localhost:8083

## Funcionalidades principales

- Página principal del portal RedNorte.
- Login de paciente.
- Login de trabajador.
- Registro de pacientes.
- Visualización de solicitudes médicas.
- Gestión de lista de espera desde panel administrativo.
- Cambio de estado de solicitudes médicas.

## Comandos disponibles

npm install

npm run dev

npm run build

npm run preview

## Comunicación con backend

El frontend se comunica con el Backend For Frontend mediante API REST. El BFF centraliza las llamadas hacia los microservicios internos, permitiendo mantener una separación clara entre la interfaz de usuario y la lógica de negocio.

## Observaciones

Este componente frontend forma parte de una arquitectura basada en microservicios, donde cada servicio cumple una responsabilidad específica dentro de la plataforma RedNorte.