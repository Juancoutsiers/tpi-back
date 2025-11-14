# TPI Backend - Sistema de Logística de Transporte

Sistema de gestión logística para transporte terrestre de contenedores, desarrollado con microservicios en Java 21 y Spring Boot 3.2.

## Arquitectura

El sistema está compuesto por:

- **API Gateway** (Puerto 8000): Punto de entrada único para todas las peticiones
- **Management Service** (Puerto 8081): Gestión de clientes, contenedores, depósitos y tarifas
- **Fleet Service** (Puerto 8082): Gestión de flota de camiones y transportistas
- **Logistics Service** (Puerto 8083): Gestión de solicitudes, rutas y tramos
- **PostgreSQL** (Puerto 5432): Base de datos relacional
- **Keycloak** (Puerto 8080): Servidor de autenticación y autorización

## Tecnologías Utilizadas

- Java 21 LTS
- Spring Boot 3.2.0
- Spring Cloud Gateway
- Spring Data JPA
- Spring Security + OAuth2
- PostgreSQL 16
- Keycloak 23
- Docker & Docker Compose
- Maven
- Swagger/OpenAPI 3.0

## Requisitos Previos

- Docker y Docker Compose instalados
- Java 21 JDK (para desarrollo local)
- Maven 3.9+ (para desarrollo local)
- Variable de entorno `GOOGLE_MAPS_API_KEY` configurada

## Instalación y Ejecución

### 1. Clonar el repositorio

```bash
git clone <repository-url>
cd tpi-backend
```

### 2. Configurar variables de entorno

Crear un archivo `.env` en la raíz del proyecto:

```env
GOOGLE_MAPS_API_KEY=tu_api_key_de_google_maps
```

### 3. Levantar los servicios con Docker Compose

```bash
docker-compose up --build
```

Este comando:
- Construye las imágenes Docker de cada microservicio
- Levanta PostgreSQL y Keycloak
- Inicia los 3 microservicios y el API Gateway
- Configura la red interna entre servicios

### 4. Verificar que los servicios estén corriendo

- API Gateway: http://localhost:8000
- Management Service: http://localhost:8081/swagger-ui.html
- Fleet Service: http://localhost:8082/swagger-ui.html
- Logistics Service: http://localhost:8083/swagger-ui.html
- Keycloak Admin: http://localhost:8080

## Configuración de Keycloak

### 1. Acceder a Keycloak

- URL: http://localhost:8080
- Usuario: `admin`
- Contraseña: `admin`

### 2. Crear Realm

1. Crear un nuevo realm llamado `tpi-logistics`

### 3. Crear Roles

Crear los siguientes roles en el realm:
- `CLIENTE`
- `OPERADOR`
- `TRANSPORTISTA`

### 4. Crear Usuarios de Prueba

**Cliente:**
- Username: `cliente1`
- Password: `cliente123`
- Rol: `CLIENTE`

**Operador:**
- Username: `operador1`
- Password: `operador123`
- Rol: `OPERADOR`

**Transportista:**
- Username: `transportista1`
- Password: `transportista123`
- Rol: `TRANSPORTISTA`

### 5. Obtener Token de Acceso

```bash
curl -X POST 'http://localhost:8080/realms/tpi-logistics/protocol/openid-connect/token' \
  -H 'Content-Type: application/x-www-form-urlencoded' \
  -d 'username=operador1' \
  -d 'password=operador123' \
  -d 'grant_type=password' \
  -d 'client_id=account'
```

## Endpoints Principales

Todos los endpoints deben accederse a través del API Gateway en `http://localhost:8000`

### Management Service

**Depósitos:**
- `POST /api/v1/depositos` - Crear depósito (OPERADOR)
- `GET /api/v1/depositos` - Listar depósitos (OPERADOR)
- `GET /api/v1/depositos/{id}` - Obtener depósito (OPERADOR)
- `PUT /api/v1/depositos/{id}` - Actualizar depósito (OPERADOR)

**Tarifas:**
- `POST /api/v1/tarifas` - Crear tarifa (OPERADOR)
- `GET /api/v1/tarifas` - Listar tarifas (OPERADOR)
- `GET /api/v1/tarifas/{id}` - Obtener tarifa (OPERADOR)
- `PUT /api/v1/tarifas/{id}` - Actualizar tarifa (OPERADOR)

### Fleet Service

**Camiones:**
- `POST /api/v1/camiones` - Registrar camión (OPERADOR)
- `GET /api/v1/camiones` - Listar camiones (OPERADOR, TRANSPORTISTA)
- `GET /api/v1/camiones/{id}` - Obtener camión (OPERADOR, TRANSPORTISTA)
- `PUT /api/v1/camiones/{id}` - Actualizar camión (OPERADOR)
- `PATCH /api/v1/camiones/{id}/disponibilidad` - Cambiar disponibilidad (OPERADOR)
- `GET /api/v1/camiones/disponibles` - Camiones disponibles con capacidad (OPERADOR)

### Logistics Service

**Solicitudes:**
- `POST /api/v1/solicitudes` - Crear solicitud (CLIENTE)
- `GET /api/v1/solicitudes` - Listar solicitudes (OPERADOR)
- `GET /api/v1/solicitudes/{id}` - Obtener solicitud (CLIENTE, OPERADOR)

**Contenedores:**
- `GET /api/v1/contenedores/{id}/estado` - Consultar estado (CLIENTE)
- `GET /api/v1/contenedores/pendientes` - Contenedores pendientes (OPERADOR)

**Rutas:**
- `POST /api/v1/rutas/estimar` - Estimar ruta (OPERADOR)
- `POST /api/v1/rutas/{id}/asignar` - Asignar ruta (OPERADOR)

**Tramos:**
- `PUT /api/v1/tramos/{id}/asignar-camion` - Asignar camión (OPERADOR)
- `PATCH /api/v1/tramos/{id}/iniciar` - Iniciar tramo (TRANSPORTISTA)
- `PATCH /api/v1/tramos/{id}/finalizar` - Finalizar tramo (TRANSPORTISTA)

## Modelo de Datos

### Management Service
- `CLIENTE`: Datos de clientes
- `CONTENEDORES`: Contenedores a transportar
- `DEPOSITOS`: Depósitos intermedios
- `TARIFAS`: Configuración de tarifas por peso/volumen
- `CONFIGURACION`: Parámetros del sistema

### Fleet Service
- `CAMIONES`: Flota de camiones disponibles

### Logistics Service
- `SOLICITUDES`: Solicitudes de transporte
- `RUTAS`: Rutas asignadas a solicitudes
- `TRAMOS`: Tramos individuales de cada ruta

## Desarrollo Local

### Compilar un microservicio

```bash
cd management-service
mvn clean package
```

### Ejecutar un microservicio localmente

```bash
java -jar target/management-service-1.0.0.jar
```

### Ver logs de un contenedor

```bash
docker-compose logs -f management-service
```

### Reiniciar un servicio

```bash
docker-compose restart management-service
```

### Detener todos los servicios

```bash
docker-compose down
```

### Eliminar volúmenes (limpia la base de datos)

```bash
docker-compose down -v
```

## Documentación API

Cada microservicio expone su documentación Swagger en:

- Management: http://localhost:8081/swagger-ui.html
- Fleet: http://localhost:8082/swagger-ui.html
- Logistics: http://localhost:8083/swagger-ui.html

## Logs

Los logs de cada servicio incluyen:
- Nivel DEBUG para componentes de negocio
- Queries SQL ejecutadas
- Validaciones de seguridad JWT

## Estructura del Proyecto

```
tpi-backend/
├── api-gateway/           # Gateway de entrada
├── management-service/    # Servicio de gestión
├── fleet-service/         # Servicio de flota
├── logistics-service/     # Servicio de logística
├── docker-compose.yml     # Orquestación de servicios
└── README.md             # Este archivo
```

## Autores

- Gonzalo Maurino Medina - 401062
- Ezequias Passon - 402046
- Juan Martin Coutsierts - 406128
- Martin Alejandro Carrizo - 400562

## Licencia

Este proyecto es parte del TPI de Backend de Aplicaciones - UTN FRC 2025
