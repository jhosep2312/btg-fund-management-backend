# BTG Fund Management Backend

Este proyecto es el backend para un sistema de gestión de fondos de inversión, diseñado para BTG. El sistema permite a los usuarios gestionar sus suscripciones a diversos fondos de inversión, realizar depósitos y retiros, y visualizar su historial de transacciones.

## Descripción

La aplicación proporciona una API REST robusta para:
- **Autenticación**: Registro e inicio de sesión de usuarios mediante JWT (JSON Web Token).
- **Gestión de Fondos**: Visualización de fondos disponibles y suscripción/cancelación de suscripciones.
- **Transacciones**: Registro y consulta del historial de movimientos financieros asociados a los fondos.
- **Seguridad**: Protección de rutas mediante roles y validación de tokens.

El sistema sigue una **Arquitectura Hexagonal (Clean Architecture)** para separar la lógica de negocio de los detalles técnicos como la base de datos y los controladores REST.

## Estructura del Proyecto

El proyecto está organizado siguiendo el patrón de arquitectura hexagonal:

```text
src/main/java/com/jose/btg_fund_management_backend/
├── auth/ (Módulo de Autenticación)
│   ├── application/       # Servicios de aplicación
│   ├── domain/            # Modelos de dominio y puertos
│   └── infrastructure/    # Adaptadores (Controladores REST, Persistencia DynamoDB, JWT Config)
├── fund/ (Módulo de Gestión de Fondos)
│   ├── application/       # Lógica de negocio para fondos y suscripciones
│   ├── domain/            # Entidades Fund y Transaction
│   └── infrastructure/    # Adaptadores (Controladores, Repositorios DynamoDB)
└── BtgFundManagementBackendApplication.java # Punto de entrada de Spring Boot
```

## Tecnologías Utilizadas

- **Java 21**: Lenguaje de programación principal.
- **Spring Boot 4.0.3**: Framework para el desarrollo de la aplicación.
- **AWS DynamoDB**: Base de datos NoSQL utilizada mediante el cliente "Enhanced".
- **Spring Security + JJWT**: Para la seguridad y manejo de autenticación basada en tokens.
- **Project Lombok**: Para reducir el código repetitivo (getters, setters, constructores).
- **Maven**: Motor de construcción y gestión de dependencias.
- **JUnit 5 / Spring Security Test**: Para pruebas unitarias y de integración.

## Aspectos a Considerar

### Requisitos Previos
- Tener instalado **Java 21** y **Maven**.
- Contar con credenciales de **AWS** (Access Key y Secret Key) con permisos suficientes para operar en **DynamoDB**.

### Configuración de Credenciales
Debes configurar tus credenciales de AWS en el archivo `src/main/resources/application.properties`:
```properties
aws.region=us-east-2
aws.credentials.access-key=TU_ACCESS_KEY
aws.credentials.secret-key=TU_SECRET_KEY
```

### Base de Datos
- Las tablas de DynamoDB deben existir o estar configuradas para que el cliente las reconozca.
- Asegúrate de que la región configurada coincida con la ubicación de tus tablas en AWS.

### Pruebas con Postman
En la raíz del proyecto se encuentra el archivo `BTG_Fund_Management_API.postman_collection.json`. Puedes importarlo en Postman para probar los endpoints de:
- `/auth/register` y `/auth/login`
- `/funds/all`
- `/funds/subscribe` y `/funds/unsubscribe`
- `/funds/transactions`

### Seguridad
- Las rutas de `/funds/**` requieren un token JWT válido en la cabecera `Authorization` siguiendo el formato `Bearer <token>`.
- El token se obtiene tras un login exitoso.
